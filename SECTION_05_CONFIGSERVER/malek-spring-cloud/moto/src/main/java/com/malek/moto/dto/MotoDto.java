package com.malek.moto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MotoDto {
    private Long id;
    private String brandName;
    private String model;
    private String brandCode;
    private String brandNameFull;

}
