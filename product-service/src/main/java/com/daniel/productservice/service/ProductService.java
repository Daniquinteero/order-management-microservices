package com.daniel.productservice.service;

import com.daniel.productservice.dto.*;
import com.daniel.productservice.entity.Product;
import com.daniel.productservice.exception.ResourceNotFoundException;
import com.daniel.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Gestiona la lógica de negocio de productos:
 * - Creación de productos
 * - Consulta de productos
 * - Actualización y eliminación
 * - Conversión a DTOs
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Crea un nuevo producto.
     */
    public ProductResponseDto createProduct(ProductRequestDto request) {
        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .active(request.getActive())
                .build();

        return mapToResponse(productRepository.save(product));
    }

    /**
     * Obtiene todos los productos.
     */
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    /**
     * Obtiene un producto por ID.
     */
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        return mapToResponse(product);
    }

    /**
     * Actualiza un producto existente.
     */
    public ProductResponseDto updateProduct(Long id, ProductRequestDto request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());
        product.setActive(request.getActive());

        return mapToResponse(productRepository.save(product));
    }

    /**
     * Elimina un producto.
     */
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        productRepository.delete(product);
    }

    /**
     * Convierte la entidad a DTO de respuesta.
     */
    private ProductResponseDto mapToResponse(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getActive()
        );
    }

    /**
     * Actualiza el stock de un producto existente.
     */
    public ProductResponseDto updateStock(Long id, UpdateStockRequestDto request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));

        product.setStock(request.getStock());

        return mapToResponse(productRepository.save(product));
    }

}