package br.com.franca.servico_service.application.dto;

import br.com.franca.servico_service.domain.enums.Categoria;
import br.com.franca.servico_service.domain.enums.NivelComplexidade;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoRequest {

    @NotBlank(message = "Nome do serviço é obrigatório.")
    private String nome;

    @Size(max = 500)
    private String descricao;

    @NotNull
    private Categoria categoria;

    @NotNull
    @Min(1)
    private Integer tempoEstimado;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal valorMaodeObra;

    @NotNull
    private NivelComplexidade nivelComplexidade;

    private List<Long> pecasEnvolvidas;

    @Min(0)
    private Integer garantia;

    private Boolean ativo = true;
    private String codigoServico;
    private Integer prazoAtendimento;
}
