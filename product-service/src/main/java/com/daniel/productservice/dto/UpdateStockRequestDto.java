package com.daniel.productservice.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO para actualizar el stock de un producto.
 */
public class UpdateStockRequestDto {

    @NotNull(message = "El stock es obligatorio")
    private Integer stock;

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}