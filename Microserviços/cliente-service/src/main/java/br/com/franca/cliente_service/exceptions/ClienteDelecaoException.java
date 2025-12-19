package br.com.franca.cliente_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class ClienteDelecaoException extends RuntimeException {
    public ClienteDelecaoException(Long id, String message) {
        super("Erro ao deletar cliente ID " + id + ": " + message);
    }
}