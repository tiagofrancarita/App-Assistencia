package br.coom.franca.ms_auth.application.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UsuarioResponse {
    private Long id;
    private String username;
    private String email;
    private String cpf;
    private boolean ativo;
    private Set<String> roles;
}