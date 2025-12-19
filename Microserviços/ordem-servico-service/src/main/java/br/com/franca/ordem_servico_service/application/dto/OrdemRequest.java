package br.com.franca.ordem_servico_service.application.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdemRequest {

    @NotNull(message = "clienteId é obrigatório")
    private Long clienteId;

    @NotEmpty(message = "Ao menos um serviço deve ser informado")
    private List<Long> servicosIds;

    @NotEmpty(message = "A OS precisa ter ao menos 1 item (produto)")
    private List<OrdemServicoItemDTO> itens;

    private LocalDateTime dataAgendamento;
    private LocalDateTime prazoConclusao;
    private Integer tempoExecucaoEstimado;
    private BigDecimal descontosAplicados;
    private BigDecimal acrescimos;
    private String observacoes;

}
