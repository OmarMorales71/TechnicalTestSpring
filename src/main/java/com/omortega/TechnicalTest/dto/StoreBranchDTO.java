package com.omortega.TechnicalTest.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StoreBranchDTO {
    private Long id;
    private String name;
    private String address;
}
