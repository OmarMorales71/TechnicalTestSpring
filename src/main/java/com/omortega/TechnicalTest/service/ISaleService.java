package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.SaleDTO;

import java.util.List;

public interface ISaleService {

    List<SaleDTO> listSales();
    SaleDTO createSale(SaleDTO saleDTO);
    SaleDTO updateSale(Long id, SaleDTO saleDTO);
    void deleteSale(Long id);
}
