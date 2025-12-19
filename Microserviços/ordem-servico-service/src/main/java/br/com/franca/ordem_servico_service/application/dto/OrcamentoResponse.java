package br.com.franca.ordem_servico_service.application.dto;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrcamentoResponse {

    private Long id;
    private Long clienteId;
    private StatusOrcamento status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAprovacao;
    private LocalDateTime validade;
    private BigDecimal valorTotal;
    private List<OrcamentoItemResponse> itens;

    // ✅ AGORA EXISTE DE VERDADE
    @Data
    public static class OrcamentoItemResponse {
        private Long produtoId;
        private String descricao;
        private Integer quantidade;
        private BigDecimal valorUnitario;
        private BigDecimal valorTotal;
    }

}
