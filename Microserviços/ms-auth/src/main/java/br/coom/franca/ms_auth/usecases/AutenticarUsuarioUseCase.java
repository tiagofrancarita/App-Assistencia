package br.coom.franca.ms_auth.usecases;

import br.coom.franca.ms_auth.application.dto.AuthResponse;
import br.coom.franca.ms_auth.application.dto.LoginRequest;

public interface AutenticarUsuarioUseCase {

    AuthResponse autenticarUsuario(LoginRequest loginRequest);

}
