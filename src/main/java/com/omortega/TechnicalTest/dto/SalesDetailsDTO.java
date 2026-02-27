package com.omortega.TechnicalTest.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesDetailsDTO {
    private Long id;
    private String product;
    private Integer productQuantity;
    private Double productPrice;
    private Double subTotal;

}
