package br.coom.franca.ms_auth.usecases;

import br.coom.franca.ms_auth.domain.model.Usuario;

public interface BuscarUsuarioPorLoginUseCase {

    Usuario buscarUsuarioPorLogin(String login);
}
