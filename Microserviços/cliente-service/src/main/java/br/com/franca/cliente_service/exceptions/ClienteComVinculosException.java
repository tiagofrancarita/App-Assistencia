package br.com.franca.cliente_service.exceptions;

public class ClienteComVinculosException extends RuntimeException {
  public ClienteComVinculosException(Long id) {
    super("Cliente com ID " + id + " possui vínculos e não pode ser excluído.");
  }
}
