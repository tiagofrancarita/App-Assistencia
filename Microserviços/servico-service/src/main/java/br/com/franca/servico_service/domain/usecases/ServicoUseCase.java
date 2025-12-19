package br.com.franca.servico_service.domain.usecases;


import br.com.franca.servico_service.application.dto.ServicoDTO;
import br.com.franca.servico_service.domain.model.Servico;

import java.util.List;

public interface ServicoUseCase {

    Servico cadastrarServico(Servico servico);
    Servico atualizarServico(Long id, Servico servico);
    Servico buscarServicoPorID(Long id);
    List<Servico> listarServicosCadastrados();
    Servico inativarServico(Long id);
    Servico ativarServico(Long id);
    List<ServicoDTO> buscaDtoPorIds(List<Long> ids);
}
