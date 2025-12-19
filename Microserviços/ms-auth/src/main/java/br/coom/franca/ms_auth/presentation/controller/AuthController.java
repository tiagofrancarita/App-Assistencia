package br.coom.franca.ms_auth.presentation.controller;

import br.coom.franca.ms_auth.application.dto.AuthResponse;
import br.coom.franca.ms_auth.application.dto.LoginRequest;
import br.coom.franca.ms_auth.application.usecase.AutenticarUsuarioUseCaseImpl;
import br.coom.franca.ms_auth.application.usecase.RenovarTokenUseCaseImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/autenticar")
@RequiredArgsConstructor
public class AuthController {

    private final AutenticarUsuarioUseCaseImpl autenticarUsuarioUseCase;
    private final RenovarTokenUseCaseImpl renovarTokenUseCase;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(autenticarUsuarioUseCase.autenticarUsuario(loginRequest));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestParam String refreshToken) {
        return ResponseEntity.ok(renovarTokenUseCase.renovarToken(refreshToken));
    }
}
