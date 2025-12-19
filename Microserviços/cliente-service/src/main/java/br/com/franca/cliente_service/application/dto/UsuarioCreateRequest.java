package br.com.franca.cliente_service.application.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class UsuarioCreateRequest {

    private String nome;
    private String email;
    private String cpf;
    private String origem; // CLIENTE
    private Long externalId; // ID do cliente
    private LocalDate dataDeNascimento;

}
