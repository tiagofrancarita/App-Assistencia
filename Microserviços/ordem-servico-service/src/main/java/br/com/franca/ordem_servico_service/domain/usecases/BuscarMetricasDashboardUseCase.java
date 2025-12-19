package br.com.franca.ordem_servico_service.domain.usecases;

import br.com.franca.ordem_servico_service.application.dto.DashboardMetricasResponse;

public interface BuscarMetricasDashboardUseCase {

    DashboardMetricasResponse buscarMetricas();
}