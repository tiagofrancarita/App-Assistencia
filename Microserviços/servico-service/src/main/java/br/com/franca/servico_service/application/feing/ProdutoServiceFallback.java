package br.com.franca.servico_service.application.feing;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.Collections;
import java.util.List;

@Component
public class ProdutoServiceFallback implements ProdutoServiceClient {

    @Override
    public List<ProdutoResponse> buscarProdutosPorIds(List<Long> ids, @RequestHeader("X-Internal-Api-Key") String internalApiKey) {

        // LOG + MÉTRICA + RETORNO SEGURO
        System.err.println("[FALLBACK] produto-service indisponível. IDs solicitados: " + ids);

        // RETORNO SEGURO PARA NÃO QUEBRAR O SERVIÇO
        return Collections.emptyList();
    }
}