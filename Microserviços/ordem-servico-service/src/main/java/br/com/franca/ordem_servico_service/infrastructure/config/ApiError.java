package br.com.franca.ordem_servico_service.infrastructure.config;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiError {

    private String traceId;
    private int status;
    private String error;
    private String message;

}
