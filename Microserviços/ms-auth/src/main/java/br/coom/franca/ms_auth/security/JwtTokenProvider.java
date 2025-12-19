package br.coom.franca.ms_auth.security;

import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtTokenProvider {

    private final Key key;
    private final Long accessTokenValiditySeconds;

    public JwtTokenProvider(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.access-token-validity-seconds}") Long accessTokenValiditySeconds
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.accessTokenValiditySeconds = accessTokenValiditySeconds;
    }

    public String generateAccessToken(UsuarioEntity usuario) {

        Instant now = Instant.now();
        Instant exp = now.plusSeconds(accessTokenValiditySeconds);

        List<String> roles = usuario.getRoles()
                .stream()
                .map(role -> role.getRoleName())
                .toList();

        return Jwts.builder()
                // 🔹 Subject lógico
                .setSubject(usuario.getUsername())

                // 🔹 Claims obrigatórios padronizados
                .claim("userId", usuario.getId())
                .claim("username", usuario.getUsername())
                .claim("roles", roles)
                .claim("origem", usuario.getOrigem().name())

                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(exp))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }

    public Long getExpiresInSeconds() {
        return accessTokenValiditySeconds;
    }

    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public Long getUserIdFromToken(String token) {
        return getClaims(token).get("userId", Long.class);
    }

    public String getUsernameFromToken(String token) {
        return getClaims(token).get("username", String.class);
    }

    @SuppressWarnings("unchecked")
    public List<String> getRolesFromToken(String token) {
        return getClaims(token).get("roles", List.class);
    }

    public String getOrigemFromToken(String token) {
        return getClaims(token).get("origem", String.class);
    }
}