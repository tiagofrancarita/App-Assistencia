package br.com.franca.ordem_servico_service.exceptions;

public class ServicoNotFoundException extends RuntimeException {
    public ServicoNotFoundException(String message) {
        super(message);
    }
}
