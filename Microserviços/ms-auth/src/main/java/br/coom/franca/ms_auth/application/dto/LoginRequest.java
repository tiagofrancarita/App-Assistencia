package br.coom.franca.ms_auth.application.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String login;
    private String senha;
}
