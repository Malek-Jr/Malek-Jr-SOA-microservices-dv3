package com.malek.moto;

import com.malek.moto.entities.Moto;
import com.malek.moto.repos.MotoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class MotoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MotoApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(MotoRepository motoRepository) {
		return args -> {
			motoRepository.save(Moto.builder()
					.motoName("Yamaha R1")
					.motoPrice(15000.0)
					.build());

		};
	}




}
