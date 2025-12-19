package br.coom.franca.ms_auth.usecases;

import br.coom.franca.ms_auth.application.dto.AuthResponse;

public interface RenovarTokenUseCase {

    AuthResponse renovarToken(String refreshToken);

}
