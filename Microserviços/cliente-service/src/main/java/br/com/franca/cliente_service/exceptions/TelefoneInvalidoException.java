package br.com.franca.cliente_service.exceptions;

public class TelefoneInvalidoException extends RuntimeException {
    public TelefoneInvalidoException(String telefone) {
        super("Telefone inválido: " + telefone);
    }
}
