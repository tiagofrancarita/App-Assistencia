package br.com.franca.cliente_service.application.dto;

import lombok.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClienteUsuarioResponse {

    // Cliente
    private Long clienteId;
    private String nomeCliente;
    private String emailCliente;
    private String cpfCnpj;
    private String telefone;
    private LocalDate dataDeNascimento;

    // Endereço
    private String cep;
    private String rua;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;

    // Usuário
    private Long usuarioId;
    private String username;
    private String senha;
    private Boolean primeiroAcesso;

}
