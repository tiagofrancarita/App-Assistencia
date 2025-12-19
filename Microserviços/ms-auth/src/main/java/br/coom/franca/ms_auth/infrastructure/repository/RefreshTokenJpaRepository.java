package br.coom.franca.ms_auth.infrastructure.repository;

import br.coom.franca.ms_auth.infrastructure.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenJpaRepository extends JpaRepository<RefreshTokenEntity, Long> {

    Optional<RefreshTokenEntity> findByToken(String token);
    void deleteByUsuarioId(Long usuarioId);
}
