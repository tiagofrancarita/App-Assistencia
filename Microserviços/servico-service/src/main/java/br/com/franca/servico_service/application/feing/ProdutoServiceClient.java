package br.com.franca.servico_service.application.feing;

import br.com.franca.servico_service.application.dto.ProdutoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "produto-service", url = "${produto.service.url}", fallback = ProdutoServiceFallback.class)
public interface ProdutoServiceClient {

    @GetMapping("/produtos/buscaFeing/ids")
    List<ProdutoResponse> buscarProdutosPorIds(
            @RequestParam("ids") List<Long> ids
    );
}