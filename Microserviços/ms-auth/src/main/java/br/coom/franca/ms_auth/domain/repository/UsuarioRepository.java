package br.coom.franca.ms_auth.domain.repository;

import br.coom.franca.ms_auth.domain.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository {

    Usuario salvar(Usuario usuario, String senhaHash); // retorna domain object
    Optional<Usuario> buscarPorId(Long id);
    Optional<Usuario> buscarPorUsername(String username);
    Optional<Usuario> buscarPorEmail(String email);
    Optional<Usuario> buscarPorCpf(String cpf);
    Optional<Usuario> buscarPorLogin(String login); // username || email || cpf
    void inativar(Long id);

}
