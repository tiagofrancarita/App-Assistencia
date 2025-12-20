package br.com.franca.servico_service.application.feing;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "produto-service", url = "${produto.service.url}", fallback = ProdutoServiceFallback.class)
public interface ProdutoServiceClient {

    @PostMapping("/produtos/buscaFeing/ids")
    List<ProdutoResponse> buscarProdutosPorIds(@RequestBody List<Long> ids,
                                               @RequestHeader("X-Internal-Api-Key") String internalApiKey);
}