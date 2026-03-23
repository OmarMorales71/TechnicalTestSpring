package com.omortega.TechnicalTest.mapper;

import com.omortega.TechnicalTest.dto.ProductDTO;
import com.omortega.TechnicalTest.dto.SaleDTO;
import com.omortega.TechnicalTest.dto.SalesDetailsDTO;
import com.omortega.TechnicalTest.dto.StoreBranchDTO;
import com.omortega.TechnicalTest.model.Product;
import com.omortega.TechnicalTest.model.Sale;
import com.omortega.TechnicalTest.model.SalesDetails;
import com.omortega.TechnicalTest.model.StoreBranch;

public class Mapper {

    public static ProductDTO toDTO(Product product){
        if (product==null) return null;

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();
    }

    public static StoreBranchDTO toDTO(StoreBranch storeBranch){
        if(storeBranch==null) return null;

        return StoreBranchDTO.builder()
                .id(storeBranch.getId())
                .name(storeBranch.getName())
                .address(storeBranch.getAddress())
                .build();
    }

    public static SaleDTO toDTO(Sale sale){
        if(sale==null)return null;

        var details = sale.getDetails().stream().map(salesDetails -> SalesDetailsDTO.builder()
                .id(salesDetails.getProduct().getId())
                .productPrice(salesDetails.getProductPrice())
                .product(salesDetails.getProduct().getName())
                .productQuantity(salesDetails.getProductQuantity())
                .subTotal(salesDetails.getProductPrice()* salesDetails.getProductQuantity())
                .build()).toList();

        var total = details.stream().mapToDouble(SalesDetailsDTO::getSubTotal).sum();

        return SaleDTO.builder()
                .id(sale.getId())
                .date(sale.getDate())
                .storeBranchId(sale.getStoreBranch().getId())
                .status(sale.getStatus())
                .salesDetails(details)
                .total(total)
                .build();

    }

    public static Product toProduct(ProductDTO productDTO) {
        return Product.builder()
                .name(productDTO.getName())
                .category(productDTO.getCategory())
                .price(productDTO.getPrice())
                .quantity(productDTO.getQuantity())
                .build();
    }

    public static StoreBranch toStoreBranch(StoreBranchDTO storeBranchDTO) {
        return StoreBranch.builder()
                .name(storeBranchDTO.getName())
                .address(storeBranchDTO.getAddress())
                .build();
    }

    public static SalesDetails toSalesDetails(SalesDetailsDTO s) {
        return SalesDetails.builder()
                .productPrice(s.getProductPrice())
                .productQuantity(s.getProductQuantity())
                .build();
    }
}
