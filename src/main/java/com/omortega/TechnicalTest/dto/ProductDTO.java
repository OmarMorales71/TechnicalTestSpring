package com.omortega.TechnicalTest.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductDTO {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private int quantity;
}
