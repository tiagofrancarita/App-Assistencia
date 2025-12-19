package br.com.franca.ordem_servico_service.application.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrcamentoRequest {

    private Long clienteId;

    private List<OrcamentoItemRequest> itens;

    private LocalDateTime validade;
}
