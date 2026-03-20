package com.daniel.orderservice.dto;

import com.daniel.orderservice.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para actualizar el estado de un pedido.
 */
public class UpdateOrderStatusRequestDto {

    @NotNull(message = "El estado es obligatorio")
    private OrderStatus status;

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
