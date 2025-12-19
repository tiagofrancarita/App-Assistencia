package br.com.franca.ordem_servico_service.application.dto;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import lombok.Data;

@Data
public class OrcamentoStatusUpdateRequest {

    private StatusOrcamento status;

}
