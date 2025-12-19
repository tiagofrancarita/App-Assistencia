package br.com.franca.servico_service.exceptions;

public class ServicoNotFoundException extends RuntimeException {
    public ServicoNotFoundException(Long id) {
        super("Serviço não encontrado: " + id);
    }
}