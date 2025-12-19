package br.coom.franca.ms_auth.domain.repository;

import java.time.Instant;
import java.util.Optional;

public interface RefreshTokenRepository {

    void salvar(String token, Long usuarioId, Instant expiryDate);
    Optional<Long> buscarUsuarioIdPorToken(String token);
    void remover(String token);
    void removerTodosDoUsuario(Long usuarioId);
}
