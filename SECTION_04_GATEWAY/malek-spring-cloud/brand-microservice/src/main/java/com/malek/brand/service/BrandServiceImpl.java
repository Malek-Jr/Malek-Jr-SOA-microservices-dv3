package com.malek.brand.service;

import com.malek.brand.dto.BrandDto;
import com.malek.brand.entities.Brand;
import com.malek.brand.repos.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    
    private  BrandRepository brandRepository;
    
   
    
    @Override
    public BrandDto getBrandByCode(String brandCode) {
       Brand brand = brandRepository.findByBrandCode(brandCode);
                

        BrandDto brandDto = new BrandDto(
                brand.getId(),
                brand.getBrandName(),
                brand.getBrandCode()
        );

        return brandDto;
    }
    
   
}