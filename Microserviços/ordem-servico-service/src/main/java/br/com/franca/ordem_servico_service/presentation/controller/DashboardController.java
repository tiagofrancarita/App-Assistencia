package br.com.franca.ordem_servico_service.presentation.controller;

import br.com.franca.ordem_servico_service.application.dto.DashboardMetricasResponse;
import br.com.franca.ordem_servico_service.domain.usecases.BuscarMetricasDashboardUseCase;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final BuscarMetricasDashboardUseCase buscarMetricasDashboardUseCase;

    public DashboardController(BuscarMetricasDashboardUseCase buscarMetricasDashboardUseCase) {
        this.buscarMetricasDashboardUseCase = buscarMetricasDashboardUseCase;
    }

    @GetMapping("/metricas")
    public DashboardMetricasResponse metricas() {
        return buscarMetricasDashboardUseCase.buscarMetricas();
    }
}