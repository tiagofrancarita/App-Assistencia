package br.com.franca.ordem_servico_service.domain.usecases;

import br.com.franca.ordem_servico_service.application.dto.ClienteDTO;
import br.com.franca.ordem_servico_service.application.dto.ProdutoDTO;
import br.com.franca.ordem_servico_service.application.dto.ServicoDTO;
import br.com.franca.ordem_servico_service.domain.model.Anexo;
import br.com.franca.ordem_servico_service.domain.model.OrdemServico;

import java.util.List;

public interface OrdemServicoUseCase {

    OrdemServico cadastrar(OrdemServico ordem);
    OrdemServico atualizar(Long id, OrdemServico ordem);
    OrdemServico buscarPorId(Long id);
    List<OrdemServico> listarTodas();
    OrdemServico alterarStatus(Long id, String novoStatus, String usuario, String observacao);
    OrdemServico adicionarAnexo(Long id, Anexo anexo);
    OrdemServico registrarPagamento(Long id, String formaPagamento, boolean foiPago);
    List<ClienteDTO> buscarClientesPorIds(List<Long> ids);
    List<ServicoDTO> buscarServicosPorIds(List<Long> ids);
    List<ProdutoDTO> buscarProdutosPorIds(List<Long> ids);


}
