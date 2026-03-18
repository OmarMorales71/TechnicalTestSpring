package com.omortega.TechnicalTest.service;

import com.omortega.TechnicalTest.dto.ProductDTO;

import java.util.List;

public interface IProductService {
    List<ProductDTO> listProducts();
    ProductDTO createProduct(ProductDTO productDTO);
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);
}
