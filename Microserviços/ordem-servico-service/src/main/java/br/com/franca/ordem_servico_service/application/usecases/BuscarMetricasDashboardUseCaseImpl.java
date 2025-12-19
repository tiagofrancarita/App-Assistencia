package br.com.franca.ordem_servico_service.application.usecases;

import br.com.franca.ordem_servico_service.application.dto.DashboardMetricasResponse;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import br.com.franca.ordem_servico_service.domain.usecases.BuscarMetricasDashboardUseCase;
import br.com.franca.ordem_servico_service.infrastructure.repository.OrdemServicoJpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BuscarMetricasDashboardUseCaseImpl implements BuscarMetricasDashboardUseCase {

    private final OrdemServicoJpaRepository ordemServicoJpaRepository;


    public BuscarMetricasDashboardUseCaseImpl(OrdemServicoJpaRepository ordemServicoJpaRepository) {
        this.ordemServicoJpaRepository = ordemServicoJpaRepository;
    }


    @Override
    public DashboardMetricasResponse buscarMetricas() {

        long abertas = ordemServicoJpaRepository.countByStatusIn(List.of(
                StatusOrdemServico.ABERTA,
                StatusOrdemServico.AGENDADA
        ));

        long emAndamento = ordemServicoJpaRepository.countByStatusIn(List.of(
                StatusOrdemServico.EM_EXECUCAO,
                StatusOrdemServico.AGUARDANDO_PECA,
                StatusOrdemServico.AGUARDANDO_APROVACAO_CLIENTE,
                StatusOrdemServico.APROVADA_CLIENTE
        ));

        long concluidas = ordemServicoJpaRepository.countByStatusIn(List.of(
                StatusOrdemServico.CONCLUIDA
        ));

        long canceladas = ordemServicoJpaRepository.countByStatusIn(List.of(
                StatusOrdemServico.CANCELADA,
                StatusOrdemServico.REPROVADA_CLIENTE
        ));

        return new DashboardMetricasResponse(
                abertas,
                emAndamento,
                concluidas,
                canceladas
        );
    }
}
