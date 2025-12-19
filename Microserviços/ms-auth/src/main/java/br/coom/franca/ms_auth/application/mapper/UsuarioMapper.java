package br.coom.franca.ms_auth.application.mapper;

import br.coom.franca.ms_auth.application.dto.UsuarioCreateRequest;
import br.coom.franca.ms_auth.application.dto.UsuarioResponse;
import br.coom.franca.ms_auth.domain.model.Role;
import br.coom.franca.ms_auth.domain.model.Usuario;
import br.coom.franca.ms_auth.infrastructure.entity.RoleEntity;
import br.coom.franca.ms_auth.infrastructure.entity.UsuarioEntity;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class UsuarioMapper {

    // ============================
    // ENTITY -> DOMAIN
    // ============================
    public Usuario toDomain(UsuarioEntity e) {
        if (e == null) return null;

        return Usuario.builder()
                .id(e.getId())
                .username(e.getUsername())
                .email(e.getEmail())
                .cpf(e.getCpf())
                .ativo(e.isAtivo())
                .origem(e.getOrigem())
                .roles(
                        e.getRoles()
                                .stream()
                                .map(this::toDomainRole)
                                .collect(Collectors.toSet())
                )
                .build();
    }

    // ============================
    // DOMAIN -> ENTITY
    // ============================
    public UsuarioEntity toEntity(Usuario u) {
        if (u == null) return null;

        UsuarioEntity e = new UsuarioEntity();
        e.setId(u.getId());
        e.setUsername(u.getUsername());
        e.setEmail(u.getEmail());
        e.setCpf(u.getCpf());
        e.setAtivo(u.isAtivo());
        e.setOrigem(u.getOrigem());
        return e;
    }

    public UsuarioEntity toEntity(UsuarioCreateRequest req) {
        if (req == null) return null;

        UsuarioEntity e = new UsuarioEntity();
        e.setUsername(req.getUsernamePreferred());
        e.setEmail(req.getEmail());
        e.setCpf(req.getCpf());
        e.setOrigem(req.getOrigem());
        e.setAtivo(true);
        return e;
    }

    // ============================
    // DOMAIN -> RESPONSE
    // ============================
    public UsuarioResponse toResponse(Usuario u) {
        if (u == null) return null;

        UsuarioResponse r = new UsuarioResponse();
        r.setId(u.getId());
        r.setUsername(u.getUsername());
        r.setEmail(u.getEmail());
        r.setCpf(u.getCpf());
        r.setAtivo(u.isAtivo());
        r.setRoles(
                u.getRoles()
                        .stream()
                        .map(Role::getRoleName)
                        .collect(Collectors.toSet())
        );

        return r;
    }

    // ============================
    // ENTITY -> RESPONSE
    // ============================
    public UsuarioResponse toResponse(UsuarioEntity e) {
        if (e == null) return null;

        UsuarioResponse r = new UsuarioResponse();
        r.setId(e.getId());
        r.setUsername(e.getUsername());
        r.setEmail(e.getEmail());
        r.setCpf(e.getCpf());
        r.setAtivo(e.isAtivo());
        r.setRoles(
                e.getRoles()
                        .stream()
                        .map(RoleEntity::getRoleName)
                        .collect(Collectors.toSet())
        );

        return r;
    }

    // ============================
    // ROLE MAPPERS AUXILIARES
    // ============================
    private Role toDomainRole(RoleEntity entity) {
        if (entity == null) return null;
        return new Role(entity.getId(), entity.getRoleName());
    }

    private RoleEntity toEntityRole(Role role) {
        if (role == null) return null;
        RoleEntity entity = new RoleEntity();
        entity.setId(role.getId());
        entity.setRoleName(role.getRoleName());
        return entity;
    }
}