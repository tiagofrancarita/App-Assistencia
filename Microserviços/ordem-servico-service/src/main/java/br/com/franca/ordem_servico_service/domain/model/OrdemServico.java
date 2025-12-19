package br.com.franca.ordem_servico_service.domain.model;

import br.com.franca.ordem_servico_service.domain.enums.FormaPagamento;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdemServico {

    private Long id;
    private Long clienteId;
    private List<Long> servicosIds;

    private LocalDateTime dataAgendamento;
    private LocalDateTime prazoConclusao;
    private Integer tempoExecucaoEstimado; // minutos
    private Integer tempoExecucaoReal; // minutos

    private List<HistoricoStatus> historicoStatus;
    private LocalDateTime dataUltimaAtualizacao;
    private String usuarioUltimaAtualizacao;

    private List<Anexo> anexos;
    private String assinaturaCliente;
    private String assinaturaResponsavel;

    private BigDecimal descontosAplicados;
    private BigDecimal acrescimos;
    private String formaPagamento;
    private Boolean foiPago;
    private LocalDateTime dataPagamento;

    private String status; // enum name
    private BigDecimal valorTotal;
    private String observacoes;

    private List<OrdemServicoItem> itens;
    private Long checklistEntradaId;
    private Long posChecklistId;

}
