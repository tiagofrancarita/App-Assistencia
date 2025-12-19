package br.com.franca.cliente_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class ClienteAtivoNaoPodeSerDeletadoException extends RuntimeException {
    public ClienteAtivoNaoPodeSerDeletadoException(Long id) {
        super("Cliente ativo com ID " + id + " não pode ser deletado sem desativação prévia");
    }
}
