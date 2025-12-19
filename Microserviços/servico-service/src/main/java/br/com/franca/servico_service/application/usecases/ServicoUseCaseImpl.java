package br.com.franca.servico_service.application.usecases;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import br.com.franca.servico_service.application.dto.ServicoDTO;
import br.com.franca.servico_service.application.feing.ProdutoServiceClient;
import br.com.franca.servico_service.domain.model.Servico;
import br.com.franca.servico_service.domain.repository.ServicoRepository;
import br.com.franca.servico_service.domain.usecases.ServicoUseCase;
import br.com.franca.servico_service.exceptions.ProdutoNotFoundException;
import br.com.franca.servico_service.exceptions.ServicoNotFoundException;
import br.com.franca.servico_service.infrastructure.gateway.ServicoProdutoGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServicoUseCaseImpl implements ServicoUseCase {

    private final ServicoRepository servicoRepository;
    private final ServicoProdutoGateway servicoProdutoGateway;

    @Override
    public Servico cadastrarServico(Servico servico) {

        log.info("Iniciando cadastro do serviço: {}", servico.getNome());

        if (servico.getPecasEnvolvidas() != null && !servico.getPecasEnvolvidas().isEmpty()) {

            log.info("Validando peças envolvidas no serviço: {}", servico.getPecasEnvolvidas());

            List<ProdutoResponse> produtos =
                    servicoProdutoGateway.buscarProdutosProtegido(servico.getPecasEnvolvidas());

            // 🚨 Produto-service fora do ar OU fallback acionado
            if (produtos.isEmpty()) {
                log.warn("Produto-service indisponível ou nenhuma peça encontrada para os IDs: {}",
                        servico.getPecasEnvolvidas());

                throw new ProdutoNotFoundException(
                        "Não foi possível validar as peças no momento. Tente novamente mais tarde."
                );
            }

            // 🚨 Alguma peça não existe
            if (produtos.size() != servico.getPecasEnvolvidas().size()) {
                log.warn(
                        "Divergência de quantidade de peças. Informadas: {} | Encontradas: {}",
                        servico.getPecasEnvolvidas().size(),
                        produtos.size()
                );

                throw new ProdutoNotFoundException(
                        "Um ou mais produtos informados não existem."
                );
            }

            log.info("Validação das peças concluída com sucesso. Total validado: {}", produtos.size());
        }

        Servico servicoSalvo = servicoRepository.save(servico);
        log.info("Serviço cadastrado com sucesso. ID: {}", servicoSalvo.getId());

        return servicoSalvo;
    }


    @Override
    public Servico atualizarServico(Long id, Servico servicoAtualizado) {
        log.info("Iniciando atualização do serviço ID: {}", id);

        try {
            log.info("Buscando serviço existente...");
            Servico servicoExistente = buscarServicoPorID(id);
            log.info("Serviço encontrado: {}", servicoExistente.getNome());

            log.info("Atualizando dados do serviço...");
            servicoExistente.setNome(servicoAtualizado.getNome());
            servicoExistente.setDescricao(servicoAtualizado.getDescricao());
            servicoExistente.setCategoria(servicoAtualizado.getCategoria());
            servicoExistente.setTempoEstimado(servicoAtualizado.getTempoEstimado());
            servicoExistente.setValorMaodeObra(servicoAtualizado.getValorMaodeObra());
            servicoExistente.setNivelComplexidade(servicoAtualizado.getNivelComplexidade());
            servicoExistente.setPecasEnvolvidas(servicoAtualizado.getPecasEnvolvidas());
            servicoExistente.setGarantia(servicoAtualizado.getGarantia());
            servicoExistente.setCodigoServico(servicoAtualizado.getCodigoServico());
            servicoExistente.setPrazoAtendimento(servicoAtualizado.getPrazoAtendimento());
            servicoExistente.setAtivo(servicoAtualizado.getAtivo());
            log.info("Dados atualizados com sucesso, persistindo no banco...");

            Servico atualizado = servicoRepository.save(servicoExistente);
            log.info("Serviço atualizado com sucesso. ID: {}", atualizado.getId());
            return atualizado;

        } catch (ServicoNotFoundException e) {
            log.warn("Serviço ID {} não encontrado para atualização: {}", id, e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao atualizar serviço ID {}.", id, e);
            throw new RuntimeException("Erro interno ao atualizar serviço.", e);
        }
    }


    @Override
    public Servico buscarServicoPorID(Long id) {
        log.info("Buscando serviço por ID: {}", id);

        return servicoRepository.findById(id)
                .map(servico -> {
                    log.info("Serviço encontrado: {}", servico.getNome());
                    return servico;
                })
                .orElseThrow(() -> {
                    log.warn("Serviço não encontrado para o ID: {}", id);
                    return new ServicoNotFoundException(id);
                });
    }

    @Override
    public List<Servico> listarServicosCadastrados() {
        log.info("Listando todos os serviços cadastrados...");
        try {
            List<Servico> servicos = servicoRepository.findAll();
            log.info("Total de serviços encontrados: {}", servicos.size());
            return servicos;
        } catch (Exception e) {
            log.error("Erro ao listar serviços cadastrados.", e);
            throw new RuntimeException("Erro ao listar serviços.", e);
        }
    }

    @Override
    public Servico inativarServico(Long id) {
        log.info("Iniciando inativação do serviço ID: {}", id);

        try {
            Servico existente = buscarServicoPorID(id);
            existente.setAtivo(false);
            Servico salvo = servicoRepository.save(existente);
            log.info("Serviço ID {} inativado com sucesso.", id);
            return salvo;

        } catch (ServicoNotFoundException e) {
            log.warn("Serviço ID {} não encontrado para inativação: {}", id, e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao inativar serviço ID {}.", id, e);
            throw new RuntimeException("Erro interno ao inativar serviço.", e);
        }
    }

    @Override
    public Servico ativarServico(Long id) {
        log.info("Iniciando ativação do serviço ID: {}", id);

        try {
            Servico existente = buscarServicoPorID(id);
            existente.setAtivo(true);
            Servico salvo = servicoRepository.save(existente);
            log.info("Serviço ID {} ativado com sucesso.", id);
            return salvo;

        } catch (ServicoNotFoundException e) {
            log.warn("Serviço ID {} não encontrado para ativação: {}", id, e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao ativar serviço ID {}.", id, e);
            throw new RuntimeException("Erro interno ao ativar serviço.", e);
        }
    }

    @Override
    public List<ServicoDTO> buscaDtoPorIds(List<Long> ids) {
        log.info("Buscando serviços via DTO pelos IDs: {}", ids);
        List<Servico> servicos = servicoRepository.findAllById(ids);

        if (servicos.isEmpty()) {
            log.warn("Nenhum serviço encontrado para os IDs: {}", ids);
        }

        return servicos.stream()
                .map(servico -> new ServicoDTO(servico.getId(), servico.getNome(), servico.getValorMaodeObra()))
                .toList();
    }
}