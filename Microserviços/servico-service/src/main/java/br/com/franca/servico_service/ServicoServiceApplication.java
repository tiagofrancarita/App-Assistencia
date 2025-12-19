package br.com.franca.servico_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ServicoServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServicoServiceApplication.class, args);
	}

}
