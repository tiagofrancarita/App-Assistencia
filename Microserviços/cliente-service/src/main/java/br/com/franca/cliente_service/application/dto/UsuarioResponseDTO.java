package br.com.franca.cliente_service.application.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponseDTO {

    private Long id;
    private String username;
    private String email;
    private String origem;
    private String senha;
}
