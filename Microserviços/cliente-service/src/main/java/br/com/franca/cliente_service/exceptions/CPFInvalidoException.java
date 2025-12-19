package br.com.franca.cliente_service.exceptions;

public class CPFInvalidoException extends RuntimeException {
    public CPFInvalidoException(String mensagem) {
        super(mensagem);
    }
}


