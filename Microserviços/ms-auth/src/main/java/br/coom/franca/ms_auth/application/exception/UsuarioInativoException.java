package br.coom.franca.ms_auth.application.exception;

public class UsuarioInativoException extends RuntimeException {

    public UsuarioInativoException() {
        super("Usuário inativo");
    }
}
