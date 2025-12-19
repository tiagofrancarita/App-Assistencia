package br.com.franca.servico_service.infrastructure.gateway;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import br.com.franca.servico_service.application.feing.ProdutoServiceClient;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class ServicoProdutoGateway {

    private final ProdutoServiceClient produtoServiceClient;

    @CircuitBreaker(name = "produtoService", fallbackMethod = "fallbackProdutos")
    public List<ProdutoResponse> buscarProdutosProtegido(List<Long> ids) {
        return produtoServiceClient.buscarProdutosPorIds(ids);
    }

    public List<ProdutoResponse> fallbackProdutos(List<Long> ids, Throwable ex) {
        log.error("produto-service indisponível. Usando fallback. IDs: {}", ids, ex);
        return Collections.emptyList();
    }
}
