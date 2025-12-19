package br.com.franca.ordem_servico_service.application.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrcamentoItemRequest {

    private Long produtoId;        // ✅ NECESSÁRIO PARA BUSCAR NO MS PRODUTO
    private String descricao;
    private Integer quantidade;
    private BigDecimal valorUnitario;


}
