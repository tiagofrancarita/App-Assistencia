package br.com.franca.cliente_service.application.mapper;

import br.com.franca.cliente_service.application.dto.ClienteDTO;
import br.com.franca.cliente_service.domain.model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    private final EnderecoMapper enderecoMapper;

    public ClienteMapper(EnderecoMapper enderecoMapper) {
        this.enderecoMapper = enderecoMapper;
    }

    public Cliente toEntity(ClienteDTO clienteDTO) {
        return Cliente.builder()
                .nome(clienteDTO.getNome())
                .cpfCnpj(clienteDTO.getCpfCnpj())
                .telefone(clienteDTO.getTelefone())
                .email(clienteDTO.getEmail())
                .dataDeNascimento(clienteDTO.getDataDeNascimento())
                .endereco(enderecoMapper.toEntity(clienteDTO.getEndereco()))
                .build();
    }

    public ClienteDTO toDTO(Cliente clienteEntity) {
        return ClienteDTO.builder()
                .nome(clienteEntity.getNome())
                .cpfCnpj(clienteEntity.getCpfCnpj())
                .telefone(clienteEntity.getTelefone())
                .email(clienteEntity.getEmail())
                .dataDeNascimento(clienteEntity.getDataDeNascimento())
                .endereco(enderecoMapper.toDTO(clienteEntity.getEndereco()))
                .build();
    }
}