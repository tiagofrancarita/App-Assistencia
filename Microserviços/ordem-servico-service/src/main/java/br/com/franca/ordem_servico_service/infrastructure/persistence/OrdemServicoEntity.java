package br.com.franca.ordem_servico_service.infrastructure.persistence;


import br.com.franca.ordem_servico_service.domain.enums.FormaPagamento;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordens_servico", indexes = {@Index(columnList = "cliente_id"), @Index(columnList = "status")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdemServicoEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @ElementCollection
    @CollectionTable(name = "ordem_servicos_ids", joinColumns = @JoinColumn(name = "ordem_id"))
    @Column(name = "servico_id")
    private List<Long> servicosIds = new ArrayList<>();

    @OneToMany(mappedBy = "ordemServico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdemServicoProdutoEntity> itens = new ArrayList<>();

    // CHECKLIST DE ENTRADA (antes da OS)
    @Column(name = "checklist_entrada_id")
    private Long checklistEntradaId;

    // PÓS CHECKLIST (testes finais)
    @Column(name = "pos_checklist_id")
    private Long posChecklistId;


    @Column(name = "data_agendamento")
    private LocalDateTime dataAgendamento;

    @Column(name = "prazo_conclusao")
    private LocalDateTime prazoConclusao;

    @Column(name = "tempo_execucao_estimado")
    private Integer tempoExecucaoEstimado;

    @Column(name = "tempo_execucao_real")
    private Integer tempoExecucaoReal;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "ordem_id")
    private List<HistoricoStatusEntity> historicoStatus = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "ordem_id")
    private List<AnexoEntity> anexos = new ArrayList<>();

    @Column(name = "data_ultima_atualizacao")
    private LocalDateTime dataUltimaAtualizacao;

    @Column(name = "usuario_ultima_atualizacao", length = 200)
    private String usuarioUltimaAtualizacao;

    @Column(name = "descontos_aplicados", precision = 19, scale = 4)
    private BigDecimal descontosAplicados;

    @Column(name = "acrescimos", precision = 19, scale = 4)
    private BigDecimal acrescimos;

    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pagamento")
    private FormaPagamento formaPagamento;

    @Column(name = "foi_pago")
    private boolean foiPago;

    @Column(name = "data_pagamento")
    private LocalDateTime dataPagamento;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 60)
    private StatusOrdemServico status;

    @Column(name = "valor_total", precision = 19, scale = 4)
    private BigDecimal valorTotal;

    @Column(name = "observacoes", length = 2000)
    private String observacoes;

}