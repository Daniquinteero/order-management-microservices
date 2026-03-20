package com.daniel.orderservice.service;

import com.daniel.orderservice.client.CustomerClient;
import com.daniel.orderservice.client.ProductClient;
import com.daniel.orderservice.dto.*;
import com.daniel.orderservice.entity.*;
import com.daniel.orderservice.exception.BusinessException;
import com.daniel.orderservice.exception.ResourceNotFoundException;
import com.daniel.orderservice.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Gestiona la lógica de negocio de pedidos:
 * - Creación de pedidos asociados a un cliente
 * - Añadir productos a un pedido con validación remota
 * - Actualización de stock y recálculo del total
 * - Obtención de pedidos
 * - Actualización de estado
 */
@Service
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final CustomerClient customerClient;
    private final ProductClient productClient;

    public OrderService(CustomerOrderRepository orderRepository,
                        CustomerClient customerClient,
                        ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.customerClient = customerClient;
        this.productClient = productClient;
    }

    /**
     * Crea un nuevo pedido para un cliente existente.
     */
    @Transactional
    public OrderResponseDto createOrder(CreateOrderRequestDto request) {
        try {
            customerClient.getCustomerById(request.getCustomerId());
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Cliente no encontrado con id: " + request.getCustomerId());
        }

        CustomerOrder order = CustomerOrder.builder()
                .customerId(request.getCustomerId())
                .status(OrderStatus.CREATED)
                .orderDate(LocalDateTime.now())
                .totalAmount(BigDecimal.ZERO)
                .build();

        return mapToResponse(orderRepository.save(order));
    }

    /**
     * Añade un producto a un pedido validando existencia, estado y stock desde product-service.
     */
    @Transactional
    public OrderResponseDto addItemToOrder(Long orderId, AddOrderItemRequestDto request) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con id: " + orderId));

        RemoteProductResponseDto product;
        try {
            product = productClient.getProductById(request.getProductId());
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Producto no encontrado con id: " + request.getProductId());
        }

        if (!Boolean.TRUE.equals(product.getActive())) {
            throw new BusinessException("El producto está inactivo");
        }

        if (product.getStock() < request.getQuantity()) {
            throw new BusinessException("Stock insuficiente para el producto: " + product.getName());
        }

        BigDecimal subtotal = product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

        OrderItem item = OrderItem.builder()
                .order(order)
                .productId(product.getId())
                .productName(product.getName())
                .quantity(request.getQuantity())
                .unitPrice(product.getPrice())
                .subtotal(subtotal)
                .build();

        order.getItems().add(item);

        int newStock = product.getStock() - request.getQuantity();
        UpdateStockRequestDto updateStockRequest = new UpdateStockRequestDto();
        updateStockRequest.setStock(newStock);
        productClient.updateStock(product.getId(), updateStockRequest);

        BigDecimal newTotal = order.getItems().stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        order.setTotalAmount(newTotal);

        return mapToResponse(orderRepository.save(order));
    }

    /**
     * Obtiene todos los pedidos.
     */
    @Transactional(readOnly = true)
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Obtiene un pedido por su ID.
     */
    @Transactional(readOnly = true)
    public OrderResponseDto getOrderById(Long id) {
        CustomerOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con id: " + id));

        return mapToResponse(order);
    }

    /**
     * Actualiza el estado de un pedido según las reglas definidas.
     */
    @Transactional
    public OrderResponseDto updateOrderStatus(Long orderId, UpdateOrderStatusRequestDto request) {
        CustomerOrder order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado con id: " + orderId));

        OrderStatus currentStatus = order.getStatus();
        OrderStatus newStatus = request.getStatus();

        if (currentStatus == OrderStatus.CANCELLED) {
            throw new BusinessException("No se puede modificar un pedido cancelado");
        }

        if (currentStatus == OrderStatus.SHIPPED) {
            throw new BusinessException("El pedido ya ha sido enviado");
        }

        order.setStatus(newStatus);

        return mapToResponse(orderRepository.save(order));
    }

    /**
     * Convierte la entidad CustomerOrder en su DTO de respuesta.
     */
    private OrderResponseDto mapToResponse(CustomerOrder order) {
        List<OrderItemResponseDto> items = order.getItems().stream()
                .map(item -> new OrderItemResponseDto(
                        item.getId(),
                        item.getProductId(),
                        item.getProductName(),
                        item.getQuantity(),
                        item.getUnitPrice(),
                        item.getSubtotal()
                ))
                .toList();

        return new OrderResponseDto(
                order.getId(),
                order.getCustomerId(),
                order.getStatus(),
                order.getOrderDate(),
                order.getTotalAmount(),
                items
        );
    }
}