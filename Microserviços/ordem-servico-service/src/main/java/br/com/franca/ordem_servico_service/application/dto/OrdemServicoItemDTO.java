package br.com.franca.ordem_servico_service.application.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdemServicoItemDTO {

    @NotNull(message = "produtoId é obrigatório")
    private Long produtoId;

    @NotNull(message = "quantidade é obrigatória")
    @Min(value = 1, message = "quantidade mínima é 1")
    private Integer quantidade;

    // Permitimos enviar optional valorUnitario (se quiser sobrescrever),
    // mas se for nulo, será preenchido a partir do produtoService
    private BigDecimal valorUnitario;}