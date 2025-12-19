package br.com.franca.cliente_service.exceptions;

public class CampoObrigatorioException extends RuntimeException {
  public CampoObrigatorioException(String campo) {
    super("O campo '" + campo + "' é obrigatório.");
  }
}
