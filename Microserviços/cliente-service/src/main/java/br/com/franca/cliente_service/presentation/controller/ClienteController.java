package br.com.franca.cliente_service.presentation.controller;

import br.com.franca.cliente_service.application.dto.ClienteDTO;
import br.com.franca.cliente_service.application.dto.ClienteUsuarioResponse;
import br.com.franca.cliente_service.application.dto.UsuarioCreateResponse;
import br.com.franca.cliente_service.application.mapper.ClienteMapper;
import br.com.franca.cliente_service.domain.model.Cliente;
import br.com.franca.cliente_service.domain.usecases.ClienteUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Gestão de Clientes - França Serviços de TI")
public class ClienteController {

        private final ClienteUseCase clienteUseCase;
        private final ClienteMapper clienteMapper;
        private final Logger log = LoggerFactory.getLogger(ClienteController.class);


    public ClienteController(ClienteUseCase clienteUseCase, ClienteMapper clienteMapper) {
        this.clienteUseCase = clienteUseCase;
        this.clienteMapper = clienteMapper;
    }

    // --- NOVO ENDPOINT PARA FEIGN ---
    @Operation(summary = "Buscar clientes por lista de IDs", description = "Retorna clientes existentes com base na lista de IDs")
    @PostMapping("/buscaFeign/ids")
    public ResponseEntity<List<ClienteDTO>> buscarClientesPorIds(@RequestBody List<Long> ids) {
        log.info("Recebida requisição Feign para buscar clientes pelos IDs: {}", ids);
        try {
            List<Cliente> clientes = clienteUseCase.buscarPorIds(ids); // criar método no usecase
            List<ClienteDTO> clientesDTO = clientes.stream()
                    .map(clienteMapper::toDTO)
                    .toList();
            log.info("Clientes retornados com sucesso. Total encontrados: {}", clientesDTO.size());
            return ResponseEntity.ok(clientesDTO);
        } catch (Exception e) {
            log.error("Erro ao buscar clientes via Feign para IDs {}: {}", ids, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/cadastraCliente")
    @Operation(summary = "Cadastrar clientes", description = "Cadastro de clientes")
    public ResponseEntity<ClienteUsuarioResponse> cadastraCliente(@RequestBody ClienteDTO clienteDTO) {
        ClienteUsuarioResponse response = clienteUseCase.cadastrar(clienteDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Busca clientes pelo id", description = "Retorna um cliente com base no ID informado pelo usuario")
    @GetMapping("buscarPorId/{id}")
    public ResponseEntity<ClienteDTO> buscarPorId(@PathVariable Long id) {
        Cliente cliente = clienteUseCase.buscarPorId(id);
        return ResponseEntity.ok(clienteMapper.toDTO(cliente));
    }

    @GetMapping("listarTodos")
    @Operation(summary = "Listar clientes", description = "Retorna todos os clientes cadastrados")
    public ResponseEntity<List<ClienteDTO>> listarTodos() {
        List<ClienteDTO> clientes = clienteUseCase.listarTodos()
                .stream()
                .map(clienteMapper::toDTO)
                .toList();
        return ResponseEntity.ok(clientes);
    }

    @Operation(summary = "Atualiza clientes", description = "Atualizar de clientes")
    @PatchMapping("/atualizarCliente/{id}")  // Usando PATCH para atualização parcial
    public ResponseEntity<ClienteDTO> atualizarCliente(@PathVariable Long id, @RequestBody @Valid ClienteDTO dto) {
        // Buscar o cliente existente
        Cliente existente = clienteUseCase.buscarPorId(id);

        // Atualizar o cliente com os dados do DTO
        Cliente atualizado = clienteUseCase.atualizar(dto, id);  // Agora o serviço espera DTO e id

        // Retornar o cliente atualizado
        return ResponseEntity.ok(clienteMapper.toDTO(atualizado));  // Retornando o DTO atualizado
    }

    @Operation(summary = "Deleta cliente com base no ID", description = "Deleta cliente com base no ID")
    @DeleteMapping("deletarCliente/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        Cliente cliente = clienteUseCase.buscarPorId(id);
        clienteUseCase.deletar(cliente);
        return ResponseEntity.noContent().build();
    }
}