package com.malek.moto;

import com.malek.moto.entities.Moto;
import com.malek.moto.repos.MotoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@EnableFeignClients
@SpringBootApplication
public class MotoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MotoApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(MotoRepository motoRepository) {
		return args -> {
			motoRepository.save(Moto.builder()
					.motoName("CBR 600")
					.motoPrice(8500.00)
					 .brandCode("HD")
					.build());

		};
	}

	@Bean
	public WebClient webClient(){
		return WebClient.builder().build();
	}


}

