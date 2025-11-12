package com.malek.moto.restControllers;

import com.malek.moto.dto.APIResponseDto;
import com.malek.moto.dto.MotoDto;
import com.malek.moto.service.MotoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motos")
@RequiredArgsConstructor
public class MotoController {
    
    private final MotoService motoService;
    
    @PostMapping
    public ResponseEntity<MotoDto> createMoto(@RequestBody MotoDto motoDto) {
        MotoDto createdMoto = motoService.saveMoto(motoDto);
        return new ResponseEntity<>(createdMoto, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MotoDto> getMotoById(@PathVariable Long id) {
        MotoDto moto = motoService.getMotoById(id);
        return ResponseEntity.ok(moto);
    }
    
    @GetMapping
    public ResponseEntity<List<MotoDto>> getAllMotos() {
        List<MotoDto> motos = motoService.getAllMotos();
        return ResponseEntity.ok(motos);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MotoDto> updateMoto(@PathVariable Long id, @RequestBody MotoDto motoDto) {
        MotoDto updatedMoto = motoService.updateMoto(id, motoDto);
        return ResponseEntity.ok(updatedMoto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMoto(@PathVariable Long id) {
        motoService.deleteMoto(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/brand/{brandCode}")
    public ResponseEntity<List<MotoDto>> getMotosByBrandCode(@PathVariable String brandCode) {
        List<MotoDto> motos = motoService.getMotosByBrandCode(brandCode);
        return ResponseEntity.ok(motos);
    }
    
    @GetMapping("/{id}/with-brand")
    public ResponseEntity<APIResponseDto> getMotoWithBrand(@PathVariable Long id) {
        APIResponseDto response = motoService.getMotoWithBrand(id);
        return ResponseEntity.ok(response);
    }
}