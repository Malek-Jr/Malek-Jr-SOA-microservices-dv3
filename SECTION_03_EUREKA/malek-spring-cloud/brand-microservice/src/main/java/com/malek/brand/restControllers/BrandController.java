package com.malek.brand.restControllers;

import com.malek.brand.dto.BrandDto;
import com.malek.brand.service.BrandService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/brands")
@AllArgsConstructor
public class BrandController {
    private BrandService brandService;

    @GetMapping("{brandCode}")
    public ResponseEntity<BrandDto> getBrandByCode(@PathVariable("brandCode") String brandCode )
    {
        return  new ResponseEntity<BrandDto>(
                brandService.getBrandByCode(brandCode), HttpStatus.OK);
    }
}