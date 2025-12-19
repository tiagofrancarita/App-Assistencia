package br.com.franca.cliente_service.application.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UsuarioCreateResponse {

    private Long id;
    private String username;
    private String email;
    private String cpf;
    private String senha;
    private LocalDate dataDeNascimento;


}
