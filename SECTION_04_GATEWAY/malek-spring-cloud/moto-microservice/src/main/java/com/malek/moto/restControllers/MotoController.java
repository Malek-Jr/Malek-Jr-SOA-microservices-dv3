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
    
   
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getMotoById(@PathVariable("id") Long id )
    {
        return new ResponseEntity<APIResponseDto>(
                motoService.getMotoById(id), HttpStatus.OK);
    }

    
}