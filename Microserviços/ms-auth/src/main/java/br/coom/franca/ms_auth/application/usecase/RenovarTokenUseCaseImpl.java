package br.coom.franca.ms_auth.application.usecase;

import br.coom.franca.ms_auth.application.dto.AuthResponse;
import br.coom.franca.ms_auth.infrastructure.entity.RefreshTokenEntity;
import br.coom.franca.ms_auth.infrastructure.repository.RefreshTokenJpaRepository;
import br.coom.franca.ms_auth.security.JwtTokenProvider;
import br.coom.franca.ms_auth.usecases.RenovarTokenUseCase;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RenovarTokenUseCaseImpl implements RenovarTokenUseCase {

    private final RefreshTokenJpaRepository refreshRepo;
    private final JwtTokenProvider jwtProvider;
    private final Environment env;

    @Override
    @Transactional
    public AuthResponse renovarToken(String refreshToken) {
        RefreshTokenEntity rt = refreshRepo.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token inválido"));

        if (rt.getExpiryDate().isBefore(Instant.now())) {
            refreshRepo.delete(rt);
            throw new RuntimeException("Refresh token expirado");
        }

        var usuario = rt.getUsuario();
        // invalidar antigo
        refreshRepo.delete(rt);

        // gerar novo refresh
        String newRefresh = UUID.randomUUID().toString();
        RefreshTokenEntity newRt = new RefreshTokenEntity();
        long refreshDays = Long.parseLong(env.getProperty("jwt.refresh-token-validity-days", "30"));
        newRt.setExpiryDate(Instant.now().plusSeconds(refreshDays * 24 * 3600));
        newRt.setToken(newRefresh);
        newRt.setUsuario(usuario);
        refreshRepo.save(newRt);

        // gerar novo access
        String newAccess = jwtProvider.generateAccessToken(usuario);
        long expiresIn = jwtProvider.getExpiresInSeconds();

        return new AuthResponse("Bearer", newAccess, expiresIn, newRefresh, Instant.now().toString());
    }
}
