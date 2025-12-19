package br.com.franca.cliente_service.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "enderecos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Rua é obrigatória")
    @Column(nullable = false, length = 100)
    private String rua;

    @NotBlank(message = "Número é obrigatório")
    @Column(nullable = false, length = 10)
    private String numero;

    @NotBlank(message = "Bairro é obrigatório")
    @Column(nullable = false, length = 50)
    private String bairro;

    @NotBlank(message = "Cidade é obrigatória")
    @Column(nullable = false, length = 50)
    private String cidade;

    @NotBlank(message = "Estado é obrigatório")
    @Column(nullable = false, length = 50)
    private String estado;

    @NotBlank(message = "CEP é obrigatório")
    @Column(nullable = false, length = 10)
    private String cep;

    @NotBlank(message = "Complemento é obrigatório")
    @Column(nullable = false, length = 50)
    private String complemento;

}