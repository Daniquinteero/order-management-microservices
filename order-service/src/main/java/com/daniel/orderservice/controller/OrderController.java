package com.daniel.orderservice.controller;

import com.daniel.orderservice.dto.*;
import com.daniel.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de pedidos.
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponseDto createOrder(@Valid @RequestBody CreateOrderRequestDto request) {
        return orderService.createOrder(request);
    }

    @PostMapping("/{orderId}/items")
    public OrderResponseDto addItemToOrder(@PathVariable Long orderId,
                                           @Valid @RequestBody AddOrderItemRequestDto request) {
        return orderService.addItemToOrder(orderId, request);
    }

    @GetMapping
    public List<OrderResponseDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/{id}")
    public OrderResponseDto getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @PatchMapping("/{id}/status")
    public OrderResponseDto updateOrderStatus(@PathVariable Long id,
                                              @Valid @RequestBody UpdateOrderStatusRequestDto request) {
        return orderService.updateOrderStatus(id, request);
    }
}
