package br.com.franca.cliente_service.exceptions;

public class NenhumClienteEncontradoException extends RuntimeException {
    public NenhumClienteEncontradoException() {
        super("Nenhum cliente encontrado.");
    }
}
