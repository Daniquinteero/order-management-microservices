package com.daniel.productservice.repository;

import com.daniel.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para gestionar los productos.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}