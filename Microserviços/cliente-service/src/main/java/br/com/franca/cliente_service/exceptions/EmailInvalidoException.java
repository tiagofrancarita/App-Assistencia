package br.com.franca.cliente_service.exceptions;

public class EmailInvalidoException extends RuntimeException {
    public EmailInvalidoException(String mensagem) {
      super(mensagem);
  }
}
