package br.coom.franca.ms_auth.infrastructure.persistence;

import br.coom.franca.ms_auth.application.mapper.UsuarioMapper;
import br.coom.franca.ms_auth.domain.model.Usuario;
import br.coom.franca.ms_auth.domain.repository.UsuarioRepository;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Usuario salvar(Usuario usuario, String senhaHash) {

        UsuarioEntity e = usuarioMapper.toEntity(usuario);
        e.setSenhaHash(senhaHash);
        UsuarioEntity saved = usuarioJpaRepository.save(e);
        return usuarioMapper.toDomain(saved);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioJpaRepository.findById(id).map(usuarioMapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioJpaRepository.findByUsername(username).map(usuarioMapper::toDomain);

    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioJpaRepository.findByEmail(email).map(usuarioMapper::toDomain);

    }

    @Override
    public Optional<Usuario> buscarPorCpf(String cpf) {
        return usuarioJpaRepository.findByCpf(cpf).map(usuarioMapper::toDomain);

    }

    @Override
    public Optional<Usuario> buscarPorLogin(String login) {
        return usuarioJpaRepository.findByUsernameOrEmailOrCpf(login, login, login).map(usuarioMapper::toDomain);


    }

    @Override
    public void inativar(Long id) {
        usuarioJpaRepository.findById(id).ifPresent(e -> {
            e.setAtivo(false);
            usuarioJpaRepository.save(e);
        });
    }
}