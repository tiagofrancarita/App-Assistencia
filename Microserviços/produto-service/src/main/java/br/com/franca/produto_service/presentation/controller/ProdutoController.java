package br.com.franca.produto_service.presentation.controller;

import br.com.franca.produto_service.application.dto.ProdutoRequest;
import br.com.franca.produto_service.application.dto.ProdutoResponse;
import br.com.franca.produto_service.application.mapper.ProdutoMapper;
import br.com.franca.produto_service.domain.model.Produto;
import br.com.franca.produto_service.domain.usecases.ProdutoUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "Gerenciamento de produtos utilizados na assistência técnica")
public class ProdutoController {

    private final ProdutoUseCase produtoUseCase;

    @PostMapping("/cadastrarProduto")
    public ResponseEntity<ProdutoResponse> cadastrarProduto(@Valid @RequestBody ProdutoRequest request) {
        Produto produto = ProdutoMapper.toEntity(request);
        Produto salvo = produtoUseCase.cadastrar(produto);
        return ResponseEntity.ok(ProdutoMapper.toResponse(salvo));
    }

    @PutMapping("/atualizarProduto/{id}")
    public ResponseEntity<ProdutoResponse> atualizarProduto(@PathVariable Long id, @Valid @RequestBody ProdutoRequest request) {
        Produto produto = ProdutoMapper.toEntity(request);
        Produto atualizado = produtoUseCase.atualizar(id, produto);
        return ResponseEntity.ok(ProdutoMapper.toResponse(atualizado));
    }

    @GetMapping("/listarTodos")
    public ResponseEntity<List<ProdutoResponse>> listarTodos() {
        List<ProdutoResponse> produtos = produtoUseCase.listarTodos()
                .stream().map(ProdutoMapper::toResponse).toList();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("buscarPorId/{id}")
    public ResponseEntity<ProdutoResponse> buscarPorId(@PathVariable Long id) {
        return produtoUseCase.buscarPorIdOptional(id)
                .map(produto -> ResponseEntity.ok(ProdutoMapper.toResponse(produto)))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @DeleteMapping("deletarProdutoID/{id}")
    public ResponseEntity<Void> deletarProdutoID(@PathVariable Long id) {
        produtoUseCase.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/buscaFeing/ids")
    public ResponseEntity<List<ProdutoResponse>> buscaFeing(@RequestBody List<Long> ids) {
        List<ProdutoResponse> produtos = ids.stream()
                .map(id -> produtoUseCase.buscarPorIdOptional(id)
                        .map(ProdutoMapper::toResponse)
                        .orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (produtos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
        }

        return ResponseEntity.ok(produtos);
    }
}