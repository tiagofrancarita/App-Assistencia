package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "ordem_servico_produtos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdemServicoProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long produtoId;

    private Integer quantidade;

    @Column(precision = 19, scale = 4)
    private BigDecimal valorUnitario;

    @Column(precision = 19, scale = 4)
    private BigDecimal valorTotal;

    @ManyToOne
    @JoinColumn(name = "ordem_servico_id")
    private OrdemServicoEntity ordemServico;
}
