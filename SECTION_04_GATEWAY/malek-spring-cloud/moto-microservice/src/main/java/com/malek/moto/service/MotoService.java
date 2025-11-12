package com.malek.moto.service;

import com.malek.moto.dto.APIResponseDto;
import com.malek.moto.dto.MotoDto;

import java.util.List;

public interface MotoService {
  
    APIResponseDto getMotoById(Long id);
  
}