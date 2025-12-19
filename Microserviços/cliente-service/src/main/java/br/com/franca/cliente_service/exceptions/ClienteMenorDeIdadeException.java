package br.com.franca.cliente_service.exceptions;

public class ClienteMenorDeIdadeException extends RuntimeException {
    public ClienteMenorDeIdadeException(String message) {
        super(message);
    }
}