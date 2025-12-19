package br.coom.franca.ms_auth.usecases;

import br.coom.franca.ms_auth.application.dto.UsuarioCreateRequest;
import br.coom.franca.ms_auth.application.dto.UsuarioCreateResponse;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;

public interface CriarUsuarioUseCase {

    UsuarioCreateResponse criarUsuario(UsuarioCreateRequest usuarioCreateRequest);


}
