package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import br.coom.franca.ms_auth.usecases.InativarUsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InativarUsuarioUseCaseImpl implements InativarUsuarioUseCase {

    private final UsuarioJpaRepository usuarioRepo;


    @Override
    public void InativarUsuario(Long usuarioId) {

        var usuario = usuarioRepo.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        usuario.setAtivo(false);
        usuarioRepo.save(usuario);
    }
}