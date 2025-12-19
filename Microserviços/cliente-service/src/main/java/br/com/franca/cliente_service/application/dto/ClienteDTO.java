package br.com.franca.cliente_service.application.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Request para cadastro/atualização de cliente")
@JsonPropertyOrder({ "nome", "cpfCnpj", "telefone", "email", "dataDeNascimento", "endereco","usuario" })
public class ClienteDTO {

    private String nome;
    private String cpfCnpj;
    private String telefone;
    private String email;
    private EnderecoDTO endereco;
    private LocalDate dataDeNascimento;
    private UsuarioResponseDTO usuario;

}