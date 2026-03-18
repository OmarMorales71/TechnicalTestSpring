package com.omortega.TechnicalTest.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalesDetailsDTO {
    private Long id;
    private String product;
    private Integer productQuantity;
    private Double productPrice;
    private Double subTotal;

}
