package br.com.franca.servico_service.application.dto;

import br.com.franca.servico_service.domain.enums.Categoria;
import br.com.franca.servico_service.domain.enums.NivelComplexidade;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoResponseV1 {
    private Long id;
    private String nome;
    private String descricao;
    private Categoria categoria;
    private Integer tempoEstimado;
    private BigDecimal valorMaodeObra;
    private NivelComplexidade nivelComplexidade;
    private List<Long> pecasEnvolvidas;  // SOMENTE IDS
    private Integer garantia;
    private Boolean ativo;
    private String codigoServico;
    private Integer prazoAtendimento;
}
