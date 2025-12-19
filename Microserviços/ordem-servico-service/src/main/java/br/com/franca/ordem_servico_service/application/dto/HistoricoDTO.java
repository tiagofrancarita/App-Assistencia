package br.com.franca.ordem_servico_service.application.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistoricoDTO {

    private String status;
    private LocalDateTime dataHora;
    private String observacao;
    private String usuario;

}