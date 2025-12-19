package br.com.franca.ordem_servico_service.application.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdemResponse {

    private Long id;
    private Long clienteId;
    private List<Long> servicosIds;
    private LocalDateTime dataAgendamento;
    private LocalDateTime prazoConclusao;
    private Integer tempoExecucaoEstimado;
    private Integer tempoExecucaoReal;
    private List<HistoricoDTO> historicoStatus;
    private List<AnexoDTO> anexos;
    private LocalDateTime dataUltimaAtualizacao;
    private String usuarioUltimaAtualizacao;
    private BigDecimal descontosAplicados;
    private BigDecimal acrescimos;
    private String formaPagamento;
    private Boolean foiPago;
    private LocalDateTime dataPagamento;
    private String status;
    private BigDecimal valorTotal;
    private String observacoes;
    private List<OrdemServicoItemDTO> itens;
    private Long checklistEntradaId;
    private Long posChecklistId;
}