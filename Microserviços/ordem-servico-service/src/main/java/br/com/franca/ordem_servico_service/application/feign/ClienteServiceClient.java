package br.com.franca.ordem_servico_service.application.feign;

import br.com.franca.ordem_servico_service.application.dto.ClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "cliente-service", url = "${cliente.service.url}")
public interface ClienteServiceClient {

    @PostMapping("/clientes/buscaFeign/ids")
    List<ClienteDTO> buscarPorIds(@RequestBody List<Long> ids, @RequestHeader("X-Internal-Api-Key") String internalApiKey);

}