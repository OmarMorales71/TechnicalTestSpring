package com.omortega.TechnicalTest.dto;

import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaleDTO {
    private Long id;
    private LocalDate date;
    private String status;
    private Double total;
    private Long storeBranchId;
    private List<SalesDetailsDTO> salesDetails;
}
