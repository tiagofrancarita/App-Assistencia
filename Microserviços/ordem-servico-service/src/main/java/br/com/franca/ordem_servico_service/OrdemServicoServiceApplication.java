package br.com.franca.ordem_servico_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "br.com.franca.ordem_servico_service.application.feign")
public class OrdemServicoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrdemServicoServiceApplication.class, args);
	}

}
