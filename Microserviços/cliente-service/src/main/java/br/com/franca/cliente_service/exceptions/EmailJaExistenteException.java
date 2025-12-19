package br.com.franca.cliente_service.exceptions;

public class EmailJaExistenteException extends RuntimeException {
    public EmailJaExistenteException(String mensagem) {
        super(mensagem);
    }
}