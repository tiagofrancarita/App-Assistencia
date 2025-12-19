package br.com.franca.ordem_servico_service.application.dto;

public record DashboardMetricasResponse(
        long abertas,
        long emAndamento,
        long concluidas,
        long canceladas
) {}
