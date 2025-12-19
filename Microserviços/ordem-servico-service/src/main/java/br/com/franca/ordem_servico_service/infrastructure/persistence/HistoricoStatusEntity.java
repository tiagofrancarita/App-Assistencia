package br.com.franca.ordem_servico_service.infrastructure.persistence;


import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ordem_historico_status", indexes = {@Index(columnList = "ordem_id")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoricoStatusEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 40)
    private StatusOrdemServico status;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Column(name = "observacao", length = 2000)
    private String observacao;

    @Column(name = "usuario", length = 200)
    private String usuario;

}
