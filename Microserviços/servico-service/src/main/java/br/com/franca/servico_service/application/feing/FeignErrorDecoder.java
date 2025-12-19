package br.com.franca.servico_service.application.feing;

import br.com.franca.servico_service.exceptions.ProdutoNotFoundException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class FeignErrorDecoder implements ErrorDecoder {

    private final ErrorDecoder defaultDecoder = new Default();



    @Override
    public Exception decode(String methodKey, Response response) {
        if (response.status() == HttpStatus.NOT_FOUND.value()) {
            return new ProdutoNotFoundException("Um ou mais produtos informados não foram encontrados.");
        }
        // para outros status: delega ao decoder padrão (ou customize)
        return defaultDecoder.decode(methodKey, response);
    }
}