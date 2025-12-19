package br.com.franca.servico_service.domain.model;


import br.com.franca.servico_service.domain.enums.Categoria;
import br.com.franca.servico_service.domain.enums.NivelComplexidade;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "servicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do serviço é obrigatório.")
    @Column(nullable = false)
    private String nome;

    @Size(max = 500, message = "Descrição pode ter no máximo 500 caracteres.")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria categoria;

    @NotNull(message = "Tempo estimado é obrigatório.")
    @Min(value = 1, message = "Tempo estimado deve ser maior que zero.")
    private Integer tempoEstimado; // em minutos

    @NotNull(message = "Valor da mão de obra é obrigatório.")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que zero.")
    private BigDecimal valorMaodeObra;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelComplexidade nivelComplexidade;

    // IDs das peças envolvidas (relacionamento simplificado)
    @ElementCollection
    private List<Long> pecasEnvolvidas;

    @Min(value = 0)
    private Integer garantia; // dias

    @Column(nullable = false)
    private Boolean ativo = true;

    private String codigoServico;

    private Integer prazoAtendimento; // dias

}
