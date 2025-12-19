package br.com.franca.ordem_servico_service.application.feign;

import br.com.franca.ordem_servico_service.application.dto.ProdutoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "produto-service", url = "${produto.service.url}")
public interface ProdutoServiceClient {

    @GetMapping("/produtos/buscaFeing/ids")
    List<ProdutoDTO> buscarProdutosPorIds(@RequestBody List<Long> ids, @RequestHeader("X-Internal-Api-Key") String internalApiKey);

}