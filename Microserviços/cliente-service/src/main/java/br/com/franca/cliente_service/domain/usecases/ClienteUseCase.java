package br.com.franca.cliente_service.domain.usecases;

import br.com.franca.cliente_service.application.dto.ClienteDTO;
import br.com.franca.cliente_service.application.dto.ClienteUsuarioResponse;
import br.com.franca.cliente_service.domain.model.Cliente;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;

public interface ClienteUseCase {

    ClienteUsuarioResponse cadastrar(ClienteDTO clienteDTO);
    Cliente buscarPorId(Long id);
    List<Cliente> listarTodos();
    Cliente atualizar(ClienteDTO clienteDTO, Long id);  // Atualização parcial com DTO
    ResponseEntity<Map<String, Object>> deletar(Cliente cliente);
    List<Cliente> buscarPorIds(List<Long> ids);


}
