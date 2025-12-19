package br.com.franca.ordem_servico_service.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrcamentoItem {



    private Long id;
    private Long produtoId;         // ✅ NECESSÁRIO
    private String descricao;
    private Integer quantidade;
    private BigDecimal valorUnitario;
    private BigDecimal valorTotal;  // ✅ NECESSÁRIO PARA O SET

}
