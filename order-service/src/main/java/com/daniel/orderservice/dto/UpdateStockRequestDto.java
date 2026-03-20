package com.daniel.orderservice.dto;

import jakarta.validation.constraints.NotNull;

/**
 * DTO para solicitar la actualización de stock al product-service.
 */
public class UpdateStockRequestDto {

    @NotNull
    private Integer stock;

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}
