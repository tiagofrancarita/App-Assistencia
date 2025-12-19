package br.com.franca.ordem_servico_service.infrastructure.persistence;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orcamentos")
@Data
public class OrcamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId; // simplificado: só o id do cliente

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "orcamento_id")
    private List<OrcamentoItemEntity> itens;

    private BigDecimal valorTotal;

    @Enumerated(EnumType.STRING)
    private StatusOrcamento status;

    private LocalDateTime dataCriacao;

    private LocalDateTime dataAprovacao;

    private LocalDateTime validade;
}
