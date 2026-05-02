package com.stockflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stockflow.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}