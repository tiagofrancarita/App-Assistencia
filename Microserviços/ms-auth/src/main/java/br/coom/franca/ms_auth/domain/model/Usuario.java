package br.coom.franca.ms_auth.domain.model;

import br.coom.franca.ms_auth.domain.enums.OrigemCadastro;
import lombok.*;
import java.time.Instant;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
@Builder
public class Usuario {

    private Long id;
    private String username;
    private String email;
    private String cpf;
    private String SenhaAntiga;
    private String NovaSenha;
    private String senhaHash; // hashed
    private boolean ativo;
    private OrigemCadastro origem;
    private Set<Role> roles;
    private Instant createdAt;
    private Instant updatedAt;

}
