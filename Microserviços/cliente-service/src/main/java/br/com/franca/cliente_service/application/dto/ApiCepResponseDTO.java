package br.com.franca.cliente_service.application.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request para api de cep")
public class ApiCepResponseDTO {

    private String cep;
    private String address;
    private String district;
    private String city;
    private String state;

}