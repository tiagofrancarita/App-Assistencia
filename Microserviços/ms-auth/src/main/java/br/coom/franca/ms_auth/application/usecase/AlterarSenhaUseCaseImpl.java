package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import br.coom.franca.ms_auth.usecases.AlterarSenhaUseCase;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlterarSenhaUseCaseImpl implements AlterarSenhaUseCase {

    private final UsuarioJpaRepository usuarioRepo;
    private final PasswordEncoder encoder;

    @Override
    @Transactional
    public void AlterarSenha(UsuarioEntity usuarioEntity) {

        var usuario = usuarioRepo.findById(usuarioEntity.getId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // se quiser: validar senha antiga
        if (usuarioEntity.getSenhaAntiga() != null && !encoder.matches(usuarioEntity.getSenhaAntiga(), usuario.getSenhaHash())) {
            throw new RuntimeException("Senha antiga inválida");
        }

        usuario.setSenhaHash(encoder.encode(usuarioEntity.getNovaSenha()));
        usuarioRepo.save(usuario);
    }
}