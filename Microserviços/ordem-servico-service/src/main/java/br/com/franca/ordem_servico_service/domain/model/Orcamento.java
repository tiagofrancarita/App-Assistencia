package br.com.franca.ordem_servico_service.domain.model;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orcamento {


    private Long id;
    private Long clienteId; // simplificado: só o id do cliente
    private List<OrcamentoItem> itens;
    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    private StatusOrcamento status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAprovacao;
    private LocalDateTime validade;


}
