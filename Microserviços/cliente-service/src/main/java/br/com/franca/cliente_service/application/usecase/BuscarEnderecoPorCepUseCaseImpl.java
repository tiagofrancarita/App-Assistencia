package br.com.franca.cliente_service.application.usecase;


import br.com.franca.cliente_service.application.dto.ApiCepResponseDTO;
import br.com.franca.cliente_service.application.dto.ViaCepResponseDTO;
import br.com.franca.cliente_service.domain.usecases.BuscarEnderecoPorCepUseCase;
import br.com.franca.cliente_service.util.EnderecoUtil;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class BuscarEnderecoPorCepUseCaseImpl implements BuscarEnderecoPorCepUseCase {

    private static final Logger log = LoggerFactory.getLogger(BuscarEnderecoPorCepUseCaseImpl.class);
    private final RestTemplate restTemplate;

    public BuscarEnderecoPorCepUseCaseImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public EnderecoUtil buscar(String cep) {
        try {
            log.info("Tentando buscar endereço na API ViaCEP para CEP: {}", cep);

            ViaCepResponseDTO viaCepResponse = restTemplate.getForObject(
                    "https://viacep.com.br/ws/{cep}/json/",
                    ViaCepResponseDTO.class,
                    cep
            );

            if (viaCepResponse != null && viaCepResponse.getLogradouro() != null && viaCepResponse.getBairro() != null) {
                return EnderecoUtil.fromViaCep(viaCepResponse);
            }
        } catch (Exception e) {
            log.warn("ViaCEP falhou para CEP {}: {}", cep, e.getMessage());
        }

        try {
            log.info("Tentando buscar endereço na segunda API para CEP: {}", cep);

            ApiCepResponseDTO apiCepResponse = restTemplate.getForObject(
                    "https://cdn.apicep.com/file/apicep/{cep}.json",
                    ApiCepResponseDTO.class,
                    cep
            );

            if (apiCepResponse != null && apiCepResponse.getAddress() != null && apiCepResponse.getDistrict() != null) {
                return EnderecoUtil.fromApiCep(apiCepResponse);
            }
        } catch (Exception e) {
            log.warn("Segunda API falhou para CEP {}: {}", cep, e.getMessage());
        }

        throw new RuntimeException("Não foi possível buscar endereço para o CEP: " + cep);
    }
}