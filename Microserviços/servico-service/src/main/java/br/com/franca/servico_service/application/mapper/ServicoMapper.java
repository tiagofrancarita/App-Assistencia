package br.com.franca.servico_service.application.mapper;

import br.com.franca.servico_service.application.dto.*;
import br.com.franca.servico_service.application.feing.ProdutoServiceClient;
import br.com.franca.servico_service.domain.model.Servico;
import br.com.franca.servico_service.exceptions.ProdutoNotFoundException;

import java.util.Collections;
import java.util.List;

public class ServicoMapper {

    public static ServicoResponseV1 toResponseV1(Servico servico) {
        return ServicoResponseV1.builder()
                .id(servico.getId())
                .nome(servico.getNome())
                .descricao(servico.getDescricao())
                .categoria(servico.getCategoria())
                .tempoEstimado(servico.getTempoEstimado())
                .valorMaodeObra(servico.getValorMaodeObra())
                .nivelComplexidade(servico.getNivelComplexidade())
                .pecasEnvolvidas(servico.getPecasEnvolvidas() != null ? servico.getPecasEnvolvidas() : Collections.emptyList())
                .garantia(servico.getGarantia())
                .ativo(servico.getAtivo())
                .codigoServico(servico.getCodigoServico())
                .prazoAtendimento(servico.getPrazoAtendimento())
                .build();
    }

    public static ServicoResponseComProdutos toComProdutos(Servico servico, List<ProdutoResponse> produtos) {
        return ServicoResponseComProdutos.builder()
                .id(servico.getId())
                .nome(servico.getNome())
                .descricao(servico.getDescricao())
                .categoria(servico.getCategoria())
                .tempoEstimado(servico.getTempoEstimado())
                .valorMaodeObra(servico.getValorMaodeObra())
                .nivelComplexidade(servico.getNivelComplexidade())
                .pecasEnvolvidas(servico.getPecasEnvolvidas() != null ? servico.getPecasEnvolvidas() : Collections.emptyList())
                .produtosDetalhes(produtos != null ? produtos : Collections.emptyList())
                .garantia(servico.getGarantia())
                .ativo(servico.getAtivo())
                .codigoServico(servico.getCodigoServico())
                .prazoAtendimento(servico.getPrazoAtendimento())
                .build();
    }

    public static Servico toEntity(ServicoRequest dto) {
        return Servico.builder()
                .nome(dto.getNome())
                .descricao(dto.getDescricao())
                .categoria(dto.getCategoria())
                .tempoEstimado(dto.getTempoEstimado())
                .valorMaodeObra(dto.getValorMaodeObra())
                .nivelComplexidade(dto.getNivelComplexidade())
                .pecasEnvolvidas(dto.getPecasEnvolvidas())
                .garantia(dto.getGarantia())
                .ativo(dto.getAtivo())
                .codigoServico(dto.getCodigoServico())
                .prazoAtendimento(dto.getPrazoAtendimento())
                .build();
    }

    public static ServicoResponse toResponse(Servico entity, ProdutoServiceClient produtoClient) {
        List<ProdutoResponse> produtosDetalhes = List.of();

        if (entity.getPecasEnvolvidas() != null && !entity.getPecasEnvolvidas().isEmpty()) {
            try {
                produtosDetalhes = produtoClient.buscarProdutosPorIds(entity.getPecasEnvolvidas());
            } catch (ProdutoNotFoundException pnfe) {
                // Normalmente não deve acontecer (validação pré-save), mas se acontecer, transforma em lista vazia
                throw pnfe; // ou: produtosDetalhes = List.of(); // se preferir tolerância
            } catch (Exception e) {
                // Erro de comunicação — log e lista vazia para não quebrar retorno
                produtosDetalhes = List.of();
                // log.error("Erro ao buscar produtos: {}", e.getMessage(), e);
            }
        }

        return ServicoResponse.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .categoria(entity.getCategoria())
                .tempoEstimado(entity.getTempoEstimado())
                .valorMaodeObra(entity.getValorMaodeObra())
                .nivelComplexidade(entity.getNivelComplexidade())
                .pecasEnvolvidas(entity.getPecasEnvolvidas())
                .produtosDetalhes(produtosDetalhes)
                .garantia(entity.getGarantia())
                .ativo(entity.getAtivo())
                .codigoServico(entity.getCodigoServico())
                .prazoAtendimento(entity.getPrazoAtendimento())
                .build();
    }
}