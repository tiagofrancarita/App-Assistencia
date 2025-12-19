package br.com.franca.cliente_service.domain.repository;

import br.com.franca.cliente_service.domain.model.Cliente;
import jakarta.validation.constraints.NotBlank;

import java.util.*;


public interface ClienteRepository {

    Cliente salvar(Cliente cliente);
    Optional<Cliente> buscarPorId(Long id);
    List<Cliente> listarTodos();
    void deletar(Cliente cliente);
    Optional<Cliente> buscarPorCpfCnpj(String cpfCnpj);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByCpfCnpjAndIdNot(@NotBlank(message = "CPF ou CNPJ é obrigatório") String cpfCnpj, Long id);

}
