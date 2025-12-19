package br.coom.franca.ms_auth.presentation.controller;

import br.coom.franca.ms_auth.application.dto.UsuarioCreateRequest;
import br.coom.franca.ms_auth.application.dto.UsuarioCreateResponse;
import br.coom.franca.ms_auth.application.dto.UsuarioResponse;
import br.coom.franca.ms_auth.usecases.CriarUsuarioUseCase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/usuarios")
public class UsuarioInternalController {

    private final CriarUsuarioUseCase criarUsuarioUseCase;
    private final String internalApiKey;


    public UsuarioInternalController(
            CriarUsuarioUseCase criarUsuarioUseCase,
            @Value("${auth.internal-api-key}") String internalApiKey) {
        this.criarUsuarioUseCase = criarUsuarioUseCase;
        this.internalApiKey = internalApiKey;
    }


    @PostMapping("/criarUsuario")
    public ResponseEntity<UsuarioCreateResponse> criarUsuario(@RequestHeader("X-Internal-Api-Key") String apiKey, @RequestBody UsuarioCreateRequest usuarioCreateRequest) {

        if (!internalApiKey.equals(apiKey)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        UsuarioCreateResponse usuarioCreateResponse = criarUsuarioUseCase.criarUsuario(usuarioCreateRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCreateResponse);
    }
}
