package com.malek.moto.service;

import com.malek.moto.dto.APIResponseDto;
import com.malek.moto.dto.MotoDto;

import java.util.List;

public interface MotoService {
    MotoDto saveMoto(MotoDto motoDto);
    MotoDto getMotoById(Long id);
    List<MotoDto> getAllMotos();
    MotoDto updateMoto(Long id, MotoDto motoDto);
    void deleteMoto(Long id);
    List<MotoDto> getMotosByBrandCode(String brandCode);
    APIResponseDto getMotoWithBrand(Long motoId);
}