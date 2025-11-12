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
    public APIResponseDto  getMotoById(Long id) {
        Moto moto = motoRepository.findById(id).get();
              
        
        BrandDto brandDto = apiClient.getBrandByCode(moto.getBrandCode());
         MotoDto motoDto=  new MotoDto(
                moto.getId(),
                moto.getMotoName(),
                moto.getMotoPrice(),
                moto.getBrandCode(),
                moto.getBrandName()
        );
       APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMotoDto(motoDto);
        apiResponseDto.setBrandDto(brandDto);
        return apiResponseDto;
    }
}