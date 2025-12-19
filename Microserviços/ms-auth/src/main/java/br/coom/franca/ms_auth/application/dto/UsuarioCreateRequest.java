package br.coom.franca.ms_auth.application.dto;

import br.coom.franca.ms_auth.domain.enums.OrigemCadastro;
import lombok.Data;


@Data
public class UsuarioCreateRequest {

    private OrigemCadastro origem;
    private String nome;
    private String email;
    private String cpf;
    private String usernamePreferred;

}

