package com.malek.moto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MotoDto {
    private Long id;
    private String motoName;
    private Double motoPrice;
    private String brandCode;
     private String brandName;

}