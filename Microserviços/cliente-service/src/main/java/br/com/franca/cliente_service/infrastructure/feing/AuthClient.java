package br.com.franca.cliente_service.infrastructure.feing;

import br.com.franca.cliente_service.application.dto.UsuarioCreateRequest;
import br.com.franca.cliente_service.application.dto.UsuarioCreateResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "authClient", url = "${auth.ms-auth-url}")
public interface AuthClient {

    @PostMapping("/auth/internal/usuarios/criarUsuario")
    UsuarioCreateResponse criarUsuario(
            @RequestBody UsuarioCreateRequest request,
            @RequestHeader("X-Internal-Api-Key") String internalApiKey
    );
}