package br.coom.franca.ms_auth.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioCreateResponse {

    private Long id;
    private String username;
    private String email;
    private String cpf;
    private String senha; // 🔥 PADRÃO

}
