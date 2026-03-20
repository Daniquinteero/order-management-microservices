package com.daniel.productservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * DTO de respuesta que representa la información de un producto.
 */
@Getter
@Setter
public class ProductResponseDto {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private Boolean active;

    public ProductResponseDto() {}

    public ProductResponseDto(Long id, String name, String description,
                              BigDecimal price, Integer stock, Boolean active) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.active = active;
    }


}