package br.com.franca.cliente_service.exceptions;

public class ClienteNotFoundException extends RuntimeException {

    public ClienteNotFoundException(Long id) {
        super("Cliente não encontrado com ID: " + id);
    }
}