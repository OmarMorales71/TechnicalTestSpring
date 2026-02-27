package com.omortega.TechnicalTest.repository;

import com.omortega.TechnicalTest.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
