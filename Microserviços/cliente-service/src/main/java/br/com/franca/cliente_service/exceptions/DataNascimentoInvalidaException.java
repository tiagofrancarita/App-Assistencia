package br.com.franca.cliente_service.exceptions;

public class DataNascimentoInvalidaException extends RuntimeException {
    public DataNascimentoInvalidaException(String message) {
        super(message);
    }
}