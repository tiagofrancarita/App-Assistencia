package br.coom.franca.ms_auth.presentation.controller;


import br.coom.franca.ms_auth.application.dto.UsuarioCreateRequest;
import br.coom.franca.ms_auth.application.dto.UsuarioCreateResponse;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.usecases.CriarUsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final CriarUsuarioUseCase criarUsuarioUseCase;

    @PostMapping("/criarUsuario")
    public ResponseEntity<UsuarioCreateResponse> criarUsuario(@RequestBody UsuarioCreateRequest usuarioCreateRequest) {
        return ResponseEntity.ok(criarUsuarioUseCase.criarUsuario(usuarioCreateRequest));
    }
}
