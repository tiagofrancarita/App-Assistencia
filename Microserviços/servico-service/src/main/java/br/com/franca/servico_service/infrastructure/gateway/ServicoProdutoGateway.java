package br.com.franca.servico_service.infrastructure.gateway;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import br.com.franca.servico_service.application.feing.ProdutoServiceClient;
import br.com.franca.servico_service.infrastructure.config.AuthProperties;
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
    private final AuthProperties authProperties;


    @CircuitBreaker(name = "produtoService", fallbackMethod = "fallbackProdutos")
    public List<ProdutoResponse> buscarProdutosProtegido(List<Long> ids) {
        return produtoServiceClient.buscarProdutosPorIds(ids, authProperties.getInternalApiKey());
    }

    public List<ProdutoResponse> fallbackProdutos(List<Long> ids, Throwable ex) {
        log.error("produto-service indisponível. Usando fallback. IDs: {}", ids, ex);
        return Collections.emptyList();
    }
}
