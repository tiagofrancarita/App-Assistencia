package br.com.franca.ordem_servico_service.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoDTO {

    private Long id;
    private String nome;
    private Double precoUnitario;
    private Integer quantidadeEstoque;
    private BigDecimal valorVenda; // IMPORTANTISSIMO: BigDecimal

}