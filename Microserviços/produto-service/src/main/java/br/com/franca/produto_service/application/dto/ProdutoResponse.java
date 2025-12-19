package br.com.franca.produto_service.application.dto;

import br.com.franca.produto_service.domain.enums.Categoria;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdutoResponse {

    private Long id;
    private String nome;
    private String descricao;
    private Categoria categoria;
    private String marca;
    private String modelo;
    private String numeroSerieImei;
    private BigDecimal valorCompra;
    private BigDecimal valorVenda;
    private Integer quantidadeEstoque;
    private String fornecedor;
    private String codigoBarras;
    private String localizacaoEstoque;

}