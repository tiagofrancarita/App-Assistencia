package br.com.franca.cliente_service.infrastructure.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "br.com.franca.cliente_service.infrastructure.feing")
public class FeignConfig {
}
