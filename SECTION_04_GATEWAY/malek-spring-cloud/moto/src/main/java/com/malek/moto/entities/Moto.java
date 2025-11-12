package com.malek.moto.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Moto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "moto_name", nullable = false)
    private String motoName;
    
    @Column(name = "moto_price", nullable = false)
    private Double motoPrice;
    
    @Column(name = "brand_code", nullable = false)
    private String brandCode;
}