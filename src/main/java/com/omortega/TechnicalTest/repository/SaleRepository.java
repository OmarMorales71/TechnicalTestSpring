package com.omortega.TechnicalTest.repository;

import com.omortega.TechnicalTest.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}
