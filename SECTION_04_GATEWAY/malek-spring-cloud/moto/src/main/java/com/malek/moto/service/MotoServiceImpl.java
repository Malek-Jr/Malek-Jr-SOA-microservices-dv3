package com.malek.moto.service;

import com.malek.moto.dto.APIResponseDto;
import com.malek.moto.dto.BrandDto;
import com.malek.moto.dto.MotoDto;
import com.malek.moto.entities.Moto;
import com.malek.moto.repos.MotoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MotoServiceImpl implements MotoService {
    
    private final MotoRepository motoRepository;
    private final APIClient apiClient;
    
    @Override
    public MotoDto saveMoto(MotoDto motoDto) {
        Moto moto = Moto.builder()
                .motoName(motoDto.getMotoName())
                .motoPrice(motoDto.getMotoPrice())
                .brandCode(motoDto.getBrandCode())
                .build();
        
        Moto savedMoto = motoRepository.save(moto);
        return mapToDto(savedMoto);
    }
    
    @Override
    public MotoDto getMotoById(Long id) {
        Moto moto = motoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moto not found with id: " + id));
        return mapToDto(moto);
    }
    
    @Override
    public List<MotoDto> getAllMotos() {
        return motoRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public MotoDto updateMoto(Long id, MotoDto motoDto) {
        Moto moto = motoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Moto not found with id: " + id));
        
        moto.setMotoName(motoDto.getMotoName());
        moto.setMotoPrice(motoDto.getMotoPrice());
        moto.setBrandCode(motoDto.getBrandCode());
        
        Moto updatedMoto = motoRepository.save(moto);
        return mapToDto(updatedMoto);
    }
    
    @Override
    public void deleteMoto(Long id) {
        motoRepository.deleteById(id);
    }
    
    @Override
    public List<MotoDto> getMotosByBrandCode(String brandCode) {
        return motoRepository.findByBrandCode(brandCode).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public APIResponseDto getMotoWithBrand(Long motoId) {
        Moto moto = motoRepository.findById(motoId)
                .orElseThrow(() -> new RuntimeException("Moto not found with id: " + motoId));
        
        BrandDto brandDto = apiClient.getBrandByCode(moto.getBrandCode());
        
        MotoDto motoDto = mapToDto(moto);
        
        return APIResponseDto.builder()
                .moto(motoDto)
                .brand(brandDto)
                .build();
    }
    
    private MotoDto mapToDto(Moto moto) {
        return MotoDto.builder()
                .id(moto.getId())
                .motoName(moto.getMotoName())
                .motoPrice(moto.getMotoPrice())
                .brandCode(moto.getBrandCode())
                .build();
    }
}