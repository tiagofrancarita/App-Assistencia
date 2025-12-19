package br.com.franca.servico_service.application.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProdutoResponse {

    private Long id;
    private String nome;
    private String descricao;
    private String categoria;
    private String marca;
    private String modelo;
    private String numeroSerieImei;
    private Double valorCompra;
    private Double valorVenda;
    private Integer quantidadeEstoque;
    private String fornecedor;
    private String codigoBarras;
    private String localizacaoEstoque;

}
