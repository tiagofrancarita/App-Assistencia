package br.com.franca.cliente_service.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Gestão de Clientes - França Serviços de TI")
                        .version("1.0.0")
                        .description("Gestão de Clientes - França Serviços de TI")
                        .contact(new Contact().name("Tiago França").email("tiagofranca.rita@gmail.com"))
                );

        }
}