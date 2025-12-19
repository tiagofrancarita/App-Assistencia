package br.com.franca.cliente_service.infrastructure.persistence;

import br.com.franca.cliente_service.domain.model.Cliente;
import br.com.franca.cliente_service.domain.repository.ClienteRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClienteRepositoryImpl implements ClienteRepository  {

    private final ClienteJpaRepository clienteJpaRepository;

    public ClienteRepositoryImpl(ClienteJpaRepository clienteJpaRepository) {
        this.clienteJpaRepository = clienteJpaRepository;
    }

    @Override
    public Cliente salvar(Cliente cliente) {
        return clienteJpaRepository.save(cliente);
    }

    @Override
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteJpaRepository.findById(id);
    }

    @Override
    public Optional<Cliente> buscarPorCpfCnpj(String cpfCnpj) {
        return clienteJpaRepository.findByCpfCnpj(cpfCnpj);
    }

    @Override
    public boolean existsByEmail(String email) {
        return clienteJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return clienteJpaRepository.existsByEmailAndIdNot(email, id);
    }

    @Override
    public boolean existsByCpfCnpjAndIdNot(String cpfCnpj, Long id) {
        return clienteJpaRepository.existsByCpfCnpjAndIdNot(cpfCnpj, id);
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteJpaRepository.findAll();
    }

    @Override
    public void deletar(Cliente cliente) {
        clienteJpaRepository.delete(cliente);
    }
}