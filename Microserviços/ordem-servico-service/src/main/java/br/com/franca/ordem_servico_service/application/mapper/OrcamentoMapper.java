package br.com.franca.ordem_servico_service.application.mapper;

import br.com.franca.ordem_servico_service.application.dto.OrcamentoRequest;
import br.com.franca.ordem_servico_service.application.dto.OrcamentoResponse;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import br.com.franca.ordem_servico_service.domain.model.Orcamento;
import br.com.franca.ordem_servico_service.domain.model.OrcamentoItem;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrcamentoEntity;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrcamentoItemEntity;
import java.util.List;
import java.util.stream.Collectors;

public class OrcamentoMapper {

    // ============================
    // REQUEST → DOMAIN
    // ============================
    public static Orcamento toDomain(OrcamentoRequest request) {

        Orcamento orcamento = new Orcamento();
        orcamento.setClienteId(request.getClienteId());
        orcamento.setValidade(request.getValidade());

        List<OrcamentoItem> itens = request.getItens().stream()
                .map(i -> {
                    OrcamentoItem item = new OrcamentoItem();
                    item.setProdutoId(i.getProdutoId());
                    item.setDescricao(i.getDescricao());
                    item.setQuantidade(i.getQuantidade());

                    // ❗ NÃO seta valorUnitario nem valorTotal aqui
                    return item;
                })
                .collect(Collectors.toList());

        orcamento.setItens(itens);
        return orcamento;
    }

    // ============================
    // DOMAIN → ENTITY
    // ============================
    public static OrcamentoEntity toEntity(Orcamento orcamento) {

        OrcamentoEntity entity = new OrcamentoEntity();
        entity.setId(orcamento.getId());
        entity.setClienteId(orcamento.getClienteId());
        entity.setStatus(orcamento.getStatus());
        entity.setDataCriacao(orcamento.getDataCriacao());
        entity.setDataAprovacao(orcamento.getDataAprovacao());
        entity.setValidade(orcamento.getValidade());
        entity.setValorTotal(orcamento.getValorTotal());

        List<OrcamentoItemEntity> itens = orcamento.getItens().stream()
                .map(i -> {
                    OrcamentoItemEntity item = new OrcamentoItemEntity();

                    // ✅ CAMPOS OBRIGATÓRIOS
                    item.setProdutoId(i.getProdutoId());
                    item.setDescricao(i.getDescricao());
                    item.setQuantidade(i.getQuantidade());
                    item.setValorUnitario(i.getValorUnitario());
                    item.setValorTotal(i.getValorTotal());

                    // ✅ RELACIONAMENTO JPA
                    item.setOrcamento(entity);

                    return item;
                })
                .collect(Collectors.toList());

        entity.setItens(itens);
        return entity;
    }

    // ============================
    // ENTITY → DOMAIN
    // ============================
    public static Orcamento toDomain(OrcamentoEntity entity) {

        Orcamento orcamento = new Orcamento();
        orcamento.setId(entity.getId());
        orcamento.setClienteId(entity.getClienteId());
        orcamento.setStatus(entity.getStatus());
        orcamento.setDataCriacao(entity.getDataCriacao());
        orcamento.setDataAprovacao(entity.getDataAprovacao());
        orcamento.setValidade(entity.getValidade());
        orcamento.setValorTotal(entity.getValorTotal());

        List<OrcamentoItem> itens = entity.getItens().stream()
                .map(i -> {
                    OrcamentoItem item = new OrcamentoItem();
                    item.setProdutoId(i.getProdutoId());
                    item.setDescricao(i.getDescricao());
                    item.setQuantidade(i.getQuantidade());
                    item.setValorUnitario(i.getValorUnitario());
                    item.setValorTotal(i.getValorTotal());
                    return item;
                })
                .collect(Collectors.toList());

        orcamento.setItens(itens);
        return orcamento;
    }

    // ============================
    // DOMAIN → RESPONSE
    // ============================
    public static OrcamentoResponse toResponse(Orcamento orcamento) {

        OrcamentoResponse response = new OrcamentoResponse();
        response.setId(orcamento.getId());
        response.setClienteId(orcamento.getClienteId());
        response.setStatus(orcamento.getStatus());
        response.setDataCriacao(orcamento.getDataCriacao());
        response.setDataAprovacao(orcamento.getDataAprovacao());
        response.setValidade(orcamento.getValidade());
        response.setValorTotal(orcamento.getValorTotal());

        List<OrcamentoResponse.OrcamentoItemResponse> itens =
                orcamento.getItens().stream()
                        .map(i -> {
                            OrcamentoResponse.OrcamentoItemResponse itemResponse =
                                    new OrcamentoResponse.OrcamentoItemResponse();

                            itemResponse.setProdutoId(i.getProdutoId());
                            itemResponse.setDescricao(i.getDescricao());
                            itemResponse.setQuantidade(i.getQuantidade());
                            itemResponse.setValorUnitario(i.getValorUnitario());
                            itemResponse.setValorTotal(i.getValorTotal());

                            return itemResponse;
                        })
                        .collect(Collectors.toList());

        response.setItens(itens);
        return response;
    }
}
