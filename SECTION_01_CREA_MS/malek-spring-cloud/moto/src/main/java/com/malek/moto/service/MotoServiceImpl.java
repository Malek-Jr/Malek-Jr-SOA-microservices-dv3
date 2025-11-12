package com.malek.moto.service;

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

    @Override
    public MotoDto getMotoById(Long id) {
        Moto moto = motoRepository.findById(id).get();
        return new MotoDto(
                moto.getId(),
                moto.getMotoName(),
                moto.getMotoPrice()
        );
    }

}
