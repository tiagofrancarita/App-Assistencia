package br.com.franca.servico_service.application.feing;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import org.springframework.stereotype.Component;
import java.util.Collections;
import java.util.List;

@Component
public class ProdutoServiceFallback implements ProdutoServiceClient {

    @Override
    public List<ProdutoResponse> buscarProdutosPorIds(List<Long> ids) {

        // LOG + MÉTRICA + RETORNO SEGURO
        System.err.println("[FALLBACK] produto-service indisponível. IDs solicitados: " + ids);

        // RETORNO SEGURO PARA NÃO QUEBRAR O SERVIÇO
        return Collections.emptyList();
    }
}