package br.com.franca.cliente_service.exceptions;

public class IdInvalidoException extends RuntimeException {
    public IdInvalidoException(String mensagem) {
        super(mensagem);
    }
}
