package br.com.franca.cliente_service.infrastructure.feing;

import br.com.franca.cliente_service.application.dto.ApiCepResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "apicep", contextId = "apicepClient", url = "https://cep.awesomeapi.com.br/json")
public interface ApiCepClient {

    @GetMapping("/{cep}")
    ApiCepResponseDTO buscarCep(@PathVariable("cep") String cep);
}
