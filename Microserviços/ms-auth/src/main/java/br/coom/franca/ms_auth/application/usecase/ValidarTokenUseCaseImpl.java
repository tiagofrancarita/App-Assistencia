package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.security.JwtTokenProvider;
import br.coom.franca.ms_auth.usecases.ValidarTokenUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ValidarTokenUseCaseImpl  implements ValidarTokenUseCase {

    private final JwtTokenProvider jwtProvider;


    @Override
    public boolean ValidarToken(String token) {
        return jwtProvider.validateToken(token);

    }
}
