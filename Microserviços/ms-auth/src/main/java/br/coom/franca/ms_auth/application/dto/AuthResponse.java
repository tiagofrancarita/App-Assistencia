package br.coom.franca.ms_auth.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String tokenType;
    private String accessToken;
    private Long expiresIn;
    private String refreshToken;
    private String consentedOn;
}
