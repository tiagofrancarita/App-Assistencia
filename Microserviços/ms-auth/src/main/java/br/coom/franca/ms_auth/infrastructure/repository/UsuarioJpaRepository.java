package br.coom.franca.ms_auth.infrastructure.repository;

import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, Long> {

    Optional<UsuarioEntity> findByUsername(String username);
    Optional<UsuarioEntity> findByEmail(String email);
    Optional<UsuarioEntity> findByCpf(String cpf);
    Optional<UsuarioEntity> findByUsernameOrEmailOrCpf(String username, String email, String cpf);
}
