package com.malek.moto.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.malek.moto.entities.Moto;

public interface MotoRepository extends JpaRepository<Moto, Long> {
}

