package br.coom.franca.ms_auth.domain.repository;

import java.util.Optional;

public interface RoleRepository {

    Optional<String> buscarPorNome(String roleName);

}
