package br.com.franca.cliente_service.application.mapper;

import br.com.franca.cliente_service.domain.model.Endereco;
import br.com.franca.cliente_service.application.dto.EnderecoDTO;
import org.springframework.stereotype.Component;

@Component
public class EnderecoMapper {

    public Endereco toEntity(EnderecoDTO enderecoDTO) {
        if (enderecoDTO == null) return null;

        return Endereco.builder()
                .rua(enderecoDTO.getRua())
                .numero(enderecoDTO.getNumero())
                .bairro(enderecoDTO.getBairro())
                .cidade(enderecoDTO.getCidade())
                .estado(enderecoDTO.getEstado())
                .cep(enderecoDTO.getCep())
                .complemento(enderecoDTO.getComplemento())
                .build();
    }

    public EnderecoDTO toDTO(Endereco enderecoEntity) {
        if (enderecoEntity == null) return null;

        return EnderecoDTO.builder()
                .rua(enderecoEntity.getRua())
                .numero(enderecoEntity.getNumero())
                .bairro(enderecoEntity.getBairro())
                .cidade(enderecoEntity.getCidade())
                .estado(enderecoEntity.getEstado())
                .cep(enderecoEntity.getCep())
                .complemento(enderecoEntity.getComplemento())
                .build();
    }
}
