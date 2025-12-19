package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.application.mapper.UsuarioMapper;
import br.coom.franca.ms_auth.domain.model.Usuario;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import br.coom.franca.ms_auth.usecases.BuscarUsuarioPorLoginUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BuscarUsuarioPorLoginUseCaseImpl implements BuscarUsuarioPorLoginUseCase {

    private final UsuarioJpaRepository usuarioRepo;
    private final UsuarioMapper mapper;

    @Override
    public Usuario buscarUsuarioPorLogin(String login) {
        return usuarioRepo.findByUsernameOrEmailOrCpf(login, login, login)
                .map(mapper::toDomain)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }
}