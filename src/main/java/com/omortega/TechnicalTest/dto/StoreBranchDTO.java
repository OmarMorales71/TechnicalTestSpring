package com.omortega.TechnicalTest.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StoreBranchDTO {
    private Long id;
    private String name;
    private String address;
}
