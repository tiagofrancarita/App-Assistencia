package br.com.franca.ordem_servico_service.domain.model;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoStatus {

    private String status; // use enum name
    private LocalDateTime dataHora;
    private String observacao;
    private String usuario;

}
