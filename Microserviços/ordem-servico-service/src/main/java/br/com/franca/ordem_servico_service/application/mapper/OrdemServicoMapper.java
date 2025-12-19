package br.com.franca.ordem_servico_service.application.mapper;

import br.com.franca.ordem_servico_service.domain.enums.FormaPagamento;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import br.com.franca.ordem_servico_service.domain.model.Anexo;
import br.com.franca.ordem_servico_service.domain.model.HistoricoStatus;
import br.com.franca.ordem_servico_service.domain.model.OrdemServico;
import br.com.franca.ordem_servico_service.domain.model.OrdemServicoItem;
import br.com.franca.ordem_servico_service.infrastructure.persistence.AnexoEntity;
import br.com.franca.ordem_servico_service.infrastructure.persistence.HistoricoStatusEntity;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrdemServicoEntity;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrdemServicoProdutoEntity;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrdemServicoMapper {

    public OrdemServico toDomain(OrdemServicoEntity entity) {
        if (entity == null) return null;

        List<HistoricoStatus> historico = entity.getHistoricoStatus() == null ? List.of() :
                entity.getHistoricoStatus().stream()
                        .map(h -> HistoricoStatus.builder()
                                .status(h.getStatus().name())
                                .dataHora(h.getDataHora())
                                .observacao(h.getObservacao())
                                .usuario(h.getUsuario())
                                .build())
                        .collect(Collectors.toList());

        List<Anexo> anexos = entity.getAnexos() == null ? List.of() :
                entity.getAnexos().stream()
                        .map(a -> Anexo.builder()
                                .id(a.getId())
                                .nomeArquivo(a.getNomeArquivo())
                                .tipoArquivo(a.getTipoArquivo())
                                .url(a.getUrl())
                                .build())
                        .collect(Collectors.toList());

        List<OrdemServicoItem> itens = entity.getItens() == null ? List.of() :
                entity.getItens().stream()
                        .map(i -> OrdemServicoItem.builder()
                                .produtoId(i.getProdutoId())
                                .quantidade(i.getQuantidade())
                                .valorUnitario(i.getValorUnitario())
                                .valorTotal(i.getValorTotal())
                                .build())
                        .collect(Collectors.toList());

        return OrdemServico.builder()
                .id(entity.getId())
                .clienteId(entity.getClienteId())
                .servicosIds(entity.getServicosIds())
                .itens(itens)
                .checklistEntradaId(entity.getChecklistEntradaId())
                .posChecklistId(entity.getPosChecklistId())
                .dataAgendamento(entity.getDataAgendamento())
                .prazoConclusao(entity.getPrazoConclusao())
                .tempoExecucaoEstimado(entity.getTempoExecucaoEstimado())
                .tempoExecucaoReal(entity.getTempoExecucaoReal())
                .historicoStatus(historico)
                .anexos(anexos)
                .dataUltimaAtualizacao(entity.getDataUltimaAtualizacao())
                .usuarioUltimaAtualizacao(entity.getUsuarioUltimaAtualizacao())
                .descontosAplicados(entity.getDescontosAplicados())
                .acrescimos(entity.getAcrescimos())
                .formaPagamento(entity.getFormaPagamento() == null ? null : entity.getFormaPagamento().name())
                .foiPago(entity.isFoiPago())
                .dataPagamento(entity.getDataPagamento())
                .status(entity.getStatus() == null ? null : entity.getStatus().name())
                .valorTotal(entity.getValorTotal())
                .observacoes(entity.getObservacoes())
                .build();
    }

    // =========================
    // DOMAIN → ENTITY
    // =========================

    public OrdemServicoEntity toEntity(OrdemServico ordem) {
        if (ordem == null) return null;

        List<HistoricoStatusEntity> historicoEntities = ordem.getHistoricoStatus() == null ? List.of() :
                ordem.getHistoricoStatus().stream()
                        .map(h -> HistoricoStatusEntity.builder()
                                .status(StatusOrdemServico.valueOf(h.getStatus()))
                                .dataHora(h.getDataHora())
                                .observacao(h.getObservacao())
                                .usuario(h.getUsuario())
                                .build())
                        .collect(Collectors.toList());

        List<AnexoEntity> anexoEntities = ordem.getAnexos() == null ? List.of() :
                ordem.getAnexos().stream()
                        .map(a -> AnexoEntity.builder()
                                .id(a.getId())
                                .nomeArquivo(a.getNomeArquivo())
                                .tipoArquivo(a.getTipoArquivo())
                                .url(a.getUrl())
                                .build())
                        .collect(Collectors.toList());

        List<OrdemServicoProdutoEntity> itensEntities = ordem.getItens() == null ? List.of() :
                ordem.getItens().stream()
                        .map(i -> OrdemServicoProdutoEntity.builder()
                                .produtoId(i.getProdutoId())
                                .quantidade(i.getQuantidade())
                                .valorUnitario(i.getValorUnitario())
                                .valorTotal(i.getValorTotal())
                                .build())
                        .collect(Collectors.toList());

        return OrdemServicoEntity.builder()
                .id(ordem.getId())
                .clienteId(ordem.getClienteId())
                .servicosIds(ordem.getServicosIds())
                .itens(itensEntities)
                .checklistEntradaId(ordem.getChecklistEntradaId())
                .posChecklistId(ordem.getPosChecklistId())
                .dataAgendamento(ordem.getDataAgendamento())
                .prazoConclusao(ordem.getPrazoConclusao())
                .tempoExecucaoEstimado(ordem.getTempoExecucaoEstimado())
                .tempoExecucaoReal(ordem.getTempoExecucaoReal())
                .historicoStatus(historicoEntities)
                .anexos(anexoEntities)
                .dataUltimaAtualizacao(ordem.getDataUltimaAtualizacao())
                .usuarioUltimaAtualizacao(ordem.getUsuarioUltimaAtualizacao())
                .descontosAplicados(ordem.getDescontosAplicados())
                .acrescimos(ordem.getAcrescimos())
                .formaPagamento(ordem.getFormaPagamento() == null ? null : FormaPagamento.valueOf(ordem.getFormaPagamento()))
                .foiPago(Boolean.TRUE.equals(ordem.getFoiPago()))
                .dataPagamento(ordem.getDataPagamento())
                .status(ordem.getStatus() == null ? null : StatusOrdemServico.valueOf(ordem.getStatus()))
                .valorTotal(ordem.getValorTotal())
                .observacoes(ordem.getObservacoes())
                .build();
    }
}