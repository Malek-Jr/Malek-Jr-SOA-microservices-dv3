package com.malek.moto.service;

import com.malek.moto.dto.APIResponseDto;
import com.malek.moto.dto.BrandDto;
import com.malek.moto.dto.MotoDto;
import com.malek.moto.entities.Moto;
import com.malek.moto.repos.MotoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class MotoServiceImpl implements MotoService {

    private MotoRepository motoRepository;

  //  private WebClient webClient;

    private APIClient apiClient;

    @Override
    public APIResponseDto getMotoById(Long id) {
        Moto moto = motoRepository.findById(id).get();

       /* BrandDto brandDto = webClient.get()
                .uri("http://localhost:8080/api/brands/" +
                        moto.getBrandCode())
                .retrieve()
                .bodyToMono(BrandDto.class)
                .block();*/

        BrandDto brandDto = apiClient.getBrandByCode(moto.getBrandCode());


        MotoDto motoDto=  new MotoDto(
                moto.getId(),
                moto.getMotoName(),
                moto.getMotoPrice(),
                moto.getBrandCode(),
                brandDto.getBrandName()
        );


        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setMotoDto(motoDto);
        apiResponseDto.setBrandDto(brandDto);

        return apiResponseDto;


    }
}

