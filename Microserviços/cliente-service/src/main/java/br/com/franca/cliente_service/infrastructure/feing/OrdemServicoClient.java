package br.com.franca.cliente_service.infrastructure.feing;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ordem-servico-service", url = "${ordem.servico.url}")
public interface OrdemServicoClient {

    @GetMapping("/ordens/cliente/{clienteId}/vinculado")
    boolean clientePossuiVinculo(@PathVariable Long clienteId);
}
