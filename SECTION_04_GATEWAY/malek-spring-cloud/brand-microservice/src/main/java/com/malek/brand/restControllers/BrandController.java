package com.malek.brand.restControllers;

import com.malek.brand.dto.BrandDto;
import com.malek.brand.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class BrandController {
    
    private  BrandService brandService;
    
   
    
    @GetMapping("{brandCode}")
    public ResponseEntity<BrandDto> getBrandByCode(@PathVariable("brandCode") String brandCode )
    {
        return  new ResponseEntity<BrandDto>(
                brandService.getBrandByCode(brandCode), HttpStatus.OK);
    }
    
   
}