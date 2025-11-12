package com.malek.moto.service;

import com.malek.moto.dto.BrandDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name = "BRAND-SERVICE", url = "http://localhost:8081")

public interface APIClient {
    
    @GetMapping("api/brands/code/{brandCode}")
    BrandDto getBrandByCode(@PathVariable String brandCode);
}