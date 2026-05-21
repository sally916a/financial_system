package com.example.financial_system_backend.repository;

import com.example.financial_system_backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}