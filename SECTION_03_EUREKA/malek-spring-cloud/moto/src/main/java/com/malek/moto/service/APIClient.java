package com.malek.moto.service;

import com.malek.moto.dto.BrandDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "BRAND")
public interface APIClient {

    @GetMapping("api/brands/{brandCode}")
    BrandDto getBrandByCode(@PathVariable("brandCode") String brandCode);
}