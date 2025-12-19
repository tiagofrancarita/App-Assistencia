package br.com.franca.servico_service.application.dto;

import br.com.franca.servico_service.domain.enums.Categoria;
import br.com.franca.servico_service.domain.enums.NivelComplexidade;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoResponseComProdutos {
    private Long id;
    private String nome;
    private String descricao;
    private Categoria categoria;
    private Integer tempoEstimado;
    private BigDecimal valorMaodeObra;
    private NivelComplexidade nivelComplexidade;
    private List<Long> pecasEnvolvidas;
    private List<ProdutoResponse> produtosDetalhes; // preenchido via Feign
    private Integer garantia;
    private Boolean ativo;
    private String codigoServico;
    private Integer prazoAtendimento;
}
