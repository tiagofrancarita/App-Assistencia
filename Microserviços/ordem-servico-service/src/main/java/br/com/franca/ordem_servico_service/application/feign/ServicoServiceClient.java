package br.com.franca.ordem_servico_service.application.feign;

import br.com.franca.ordem_servico_service.application.dto.ClienteDTO;
import br.com.franca.ordem_servico_service.application.dto.ServicoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "servico-service", url = "${servico.service.url}")
public interface ServicoServiceClient {

    @PostMapping("/servicos/buscaFeign/ids")
    List<ServicoDTO> buscarPorIds(@RequestBody List<Long> ids);


}