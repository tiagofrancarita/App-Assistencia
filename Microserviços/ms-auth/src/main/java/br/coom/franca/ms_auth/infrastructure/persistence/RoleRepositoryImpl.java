package br.coom.franca.ms_auth.infrastructure.persistence;

import br.coom.franca.ms_auth.domain.repository.RoleRepository;
import br.coom.franca.ms_auth.infrastructure.repository.RoleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RoleRepositoryImpl  implements RoleRepository {

    private final RoleJpaRepository roleJpaRepository;

    @Override
    public Optional<String> buscarPorNome(String roleName) {
        return roleJpaRepository.findByRoleName(roleName).map(r -> r.getRoleName());

    }
}