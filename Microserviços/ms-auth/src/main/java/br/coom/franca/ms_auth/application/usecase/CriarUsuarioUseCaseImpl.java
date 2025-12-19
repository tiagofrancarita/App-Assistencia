package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.application.dto.UsuarioCreateRequest;
import br.coom.franca.ms_auth.application.dto.UsuarioCreateResponse;
import br.coom.franca.ms_auth.application.exception.CpfJaCadastradoException;
import br.coom.franca.ms_auth.application.mapper.UsuarioMapper;
import br.coom.franca.ms_auth.domain.enums.OrigemCadastro;
import br.coom.franca.ms_auth.infrastructure.entity.RoleEntity;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.RoleJpaRepository;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import br.coom.franca.ms_auth.usecases.CriarUsuarioUseCase;
import br.coom.franca.ms_auth.util.PasswordGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CriarUsuarioUseCaseImpl implements CriarUsuarioUseCase {

    private final UsuarioJpaRepository usuarioRepo;
    private final RoleJpaRepository roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    @Override
    public UsuarioCreateResponse criarUsuario(UsuarioCreateRequest usuarioCreateRequest) {

        // validate duplicates
        if (usuarioCreateRequest.getCpf() != null && usuarioRepo.findByCpf(usuarioCreateRequest.getCpf()).isPresent()) {
            throw new CpfJaCadastradoException("CPF já cadastrado" );
        }
        if (usuarioCreateRequest.getEmail() != null && usuarioRepo.findByEmail(usuarioCreateRequest.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }

        // username generation
        String username = usuarioCreateRequest.getUsernamePreferred();
        if (username == null || username.isBlank()) {
            username = generateUsernameFromName(usuarioCreateRequest.getNome());
        }
        username = ensureUniqueUsername(username);

        // generate password
        String rawPassword = PasswordGenerator.generate(8, 30);

        // garantir que não contenha nome
        if (usuarioCreateRequest.getNome() != null &&
                rawPassword.toLowerCase().contains(usuarioCreateRequest.getNome().split(" ")[0].toLowerCase())) {
            rawPassword = PasswordGenerator.generate(8, 30);
        }

        String hash = passwordEncoder.encode(rawPassword);

        // criar usuário
        UsuarioEntity user = new UsuarioEntity();
        user.setUsername(username);
        user.setEmail(usuarioCreateRequest.getEmail());
        user.setCpf(usuarioCreateRequest.getCpf());
        user.setSenhaHash(hash);

        // origem mapping
        try {
            user.setOrigem(OrigemCadastro.valueOf(String.valueOf(usuarioCreateRequest.getOrigem())));
        } catch (IllegalArgumentException e) {
            user.setOrigem(OrigemCadastro.MANUAL);
        }

        // role by origin
        String roleName = user.getOrigem() == OrigemCadastro.CLIENTE ? "ROLE_CLIENTE" : "ROLE_FUNCIONARIO";
        RoleEntity role = roleRepo.findByRoleName(roleName)
                .orElseThrow(() -> new RuntimeException("Role não encontrada"));
        user.getRoles().add(role);

        // salvar no banco com hash
        UsuarioEntity saved = usuarioRepo.save(user);

        // retornar DTO com senha pura
        return new UsuarioCreateResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                saved.getCpf(),
                rawPassword // senha em texto puro enviada somente na criação
        );
    }


    private String generateUsernameFromName(String nome) {
        if (nome == null || nome.isBlank()) return "usuario" + System.currentTimeMillis();
        String[] parts = nome.toLowerCase().split("\\s+");
        String first = parts[0];
        String last = parts.length > 1 ? parts[parts.length - 1] : "";
        String base = (first + (last.isEmpty() ? "" : "." + last)).replaceAll("[^a-z0-9\\.]", "");
        if (base.length() < 3) base = base + System.currentTimeMillis()%1000;
        return base;
    }

    private String ensureUniqueUsername(String candidate) {
        String c = candidate;
        int suffix = 0;
        while (usuarioRepo.findByUsername(c).isPresent()) {
            suffix++;
            c = candidate + suffix;
        }
        return c;
    }
}
