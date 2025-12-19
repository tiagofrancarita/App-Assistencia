package br.com.franca.produto_service.application.mapper;

import br.com.franca.produto_service.application.dto.ProdutoRequest;
import br.com.franca.produto_service.application.dto.ProdutoResponse;
import br.com.franca.produto_service.domain.model.Produto;

public class ProdutoMapper {

    public static Produto toEntity(ProdutoRequest dto) {
        return Produto.builder()
                .nome(dto.getNome())
                .categoria(dto.getCategoria())
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .numeroSerieImei(dto.getNumeroSerieImei())
                .descricao(dto.getDescricao())
                .valorCompra(dto.getValorCompra())
                .quantidadeEstoque(dto.getQuantidadeEstoque())
                .fornecedor(dto.getFornecedor())
                .codigoBarras(dto.getCodigoBarras())
                .localizacaoEstoque(dto.getLocalizacaoEstoque())
                .build();
    }

    public static ProdutoResponse toResponse(Produto entity) {
        return ProdutoResponse.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .categoria(entity.getCategoria())
                .marca(entity.getMarca())
                .modelo(entity.getModelo())
                .numeroSerieImei(entity.getNumeroSerieImei())
                .valorCompra(entity.getValorCompra())
                .valorVenda(entity.getValorVenda())
                .quantidadeEstoque(entity.getQuantidadeEstoque())
                .fornecedor(entity.getFornecedor())
                .codigoBarras(entity.getCodigoBarras())
                .localizacaoEstoque(entity.getLocalizacaoEstoque())
                .build();
    }
}