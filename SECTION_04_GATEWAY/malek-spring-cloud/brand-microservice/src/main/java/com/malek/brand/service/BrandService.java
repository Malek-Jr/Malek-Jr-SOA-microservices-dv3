package com.malek.brand.service;

import com.malek.brand.dto.BrandDto;

import java.util.List;

public interface BrandService {
 
    BrandDto getBrandByCode(String brandCode);
}