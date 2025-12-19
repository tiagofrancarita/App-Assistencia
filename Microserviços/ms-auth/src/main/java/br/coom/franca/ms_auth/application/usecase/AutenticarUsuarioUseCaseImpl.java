package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.application.dto.AuthResponse;
import br.coom.franca.ms_auth.application.dto.LoginRequest;
import br.coom.franca.ms_auth.application.exception.CredenciaisInvalidasException;
import br.coom.franca.ms_auth.application.exception.UsuarioInativoException;
import br.coom.franca.ms_auth.infrastructure.entity.RefreshTokenEntity;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import br.coom.franca.ms_auth.infrastructure.repository.RefreshTokenJpaRepository;
import br.coom.franca.ms_auth.infrastructure.repository.UsuarioJpaRepository;
import br.coom.franca.ms_auth.security.JwtTokenProvider;
import br.coom.franca.ms_auth.usecases.AutenticarUsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AutenticarUsuarioUseCaseImpl implements AutenticarUsuarioUseCase {

    private final UsuarioJpaRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtProvider;
    private final RefreshTokenJpaRepository refreshRepo;
    private final Environment env;


    @Override
    public AuthResponse autenticarUsuario(LoginRequest loginRequest) {

        String login = loginRequest.getLogin();
        UsuarioEntity usuario;

        if (login.contains("@")) {
            usuario = usuarioRepo.findByEmail(login)
                    .orElseThrow(CredenciaisInvalidasException::new);
        } else if (login.matches("\\d{11}")) {
            usuario = usuarioRepo.findByCpf(login)
                    .orElseThrow(CredenciaisInvalidasException::new);
        } else {
            usuario = usuarioRepo.findByUsername(login)
                    .orElseThrow(CredenciaisInvalidasException::new);
        }

        if (!passwordEncoder.matches(loginRequest.getSenha(), usuario.getSenhaHash())) {
            throw new CredenciaisInvalidasException();
        }

        if (!usuario.isAtivo()) {
            throw new UsuarioInativoException();
        }

        String accessToken = jwtProvider.generateAccessToken(usuario);
        long expiresIn = jwtProvider.getExpiresInSeconds();

        long refreshDays = Long.parseLong(
                env.getProperty("jwt.refresh-token-validity-days", "30")
        );

        Instant expiry = Instant.now().plusSeconds(refreshDays * 24 * 3600);

        String refreshToken = UUID.randomUUID().toString();

        RefreshTokenEntity rt = new RefreshTokenEntity();
        rt.setToken(refreshToken);
        rt.setUsuario(usuario);
        rt.setExpiryDate(expiry);

        refreshRepo.save(rt);

        return new AuthResponse(
                "Bearer",
                accessToken,
                expiresIn,
                refreshToken,
                Instant.now().toString()
        );
    }

    /**
     * Permite login por:
     * - Email
     * - CPF (11 dígitos)
     * - Username
     */
    private UsuarioEntity buscarUsuarioPorLogin(String login) {

        if (login.contains("@")) {
            return usuarioRepo.findByEmail(login.toLowerCase())
                    .orElseThrow(CredenciaisInvalidasException::new);
        }

        if (login.matches("\\d{11}")) {
            return usuarioRepo.findByCpf(login)
                    .orElseThrow(CredenciaisInvalidasException::new);
        }

        return usuarioRepo.findByUsername(login)
                .orElseThrow(CredenciaisInvalidasException::new);
    }
}
