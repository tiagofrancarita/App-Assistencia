package br.coom.franca.ms_auth.infrastructure.persistence;

import br.coom.franca.ms_auth.domain.repository.RefreshTokenRepository;
import br.coom.franca.ms_auth.infrastructure.entity.RefreshTokenEntity;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.RefreshTokenJpaRepository;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RefreshTokenRepositoryImpl implements RefreshTokenRepository {

    private final RefreshTokenJpaRepository refreshTokenJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;


    @Override
    public void salvar(String token, Long usuarioId, Instant expiryDate) {
        UsuarioEntity usuarioEntity = usuarioJpaRepository.findById(usuarioId).orElseThrow();
        RefreshTokenEntity refreshTokenEntity = new RefreshTokenEntity();
        refreshTokenEntity.setToken(token);
        refreshTokenEntity.setUsuario(usuarioEntity);
        refreshTokenEntity.setExpiryDate(expiryDate);
        refreshTokenJpaRepository.save(refreshTokenEntity);

    }

    @Override
    public Optional<Long> buscarUsuarioIdPorToken(String token) {
        return refreshTokenJpaRepository.findByToken(token).map(r -> r.getUsuario().getId());

    }

    @Override
    public void remover(String token) {
        refreshTokenJpaRepository.findByToken(token).ifPresent(refreshTokenJpaRepository::delete);


    }

    @Override
    public void removerTodosDoUsuario(Long usuarioId) {
        refreshTokenJpaRepository.deleteByUsuarioId(usuarioId);
    }
}
