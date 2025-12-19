package br.com.franca.ordem_servico_service.domain.usecases;

import br.com.franca.ordem_servico_service.application.dto.OrcamentoRequest;
import br.com.franca.ordem_servico_service.application.dto.OrcamentoResponse;
import br.com.franca.ordem_servico_service.application.dto.OrcamentoStatusUpdateRequest;
import br.com.franca.ordem_servico_service.domain.model.Orcamento;

import java.util.List;

public interface OrcamentoUseCase {

    OrcamentoResponse criarOrcamento(OrcamentoRequest orcamentoRequest);
    List<OrcamentoResponse> listarOrcamentos();
    OrcamentoResponse buscarOrcamentoPorId(Long id);
    OrcamentoResponse atualizarOrcamento(Long id, OrcamentoStatusUpdateRequest orcamentoRequest);

}