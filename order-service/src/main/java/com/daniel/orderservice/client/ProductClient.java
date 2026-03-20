package com.daniel.orderservice.client;

import com.daniel.orderservice.dto.RemoteProductResponseDto;
import com.daniel.orderservice.dto.UpdateStockRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "product-service", url = "${product-service.url}")
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    RemoteProductResponseDto getProductById(@PathVariable("id") Long id);

    @PutMapping("/api/products/{id}/stock")
    void updateStock(@PathVariable("id") Long id, @RequestBody UpdateStockRequestDto request);
}