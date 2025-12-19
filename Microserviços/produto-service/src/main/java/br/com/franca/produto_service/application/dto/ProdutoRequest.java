package br.com.franca.produto_service.application.dto;


import br.com.franca.produto_service.domain.enums.Categoria;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdutoRequest {

    @NotBlank(message = "Nome do produto é obrigatório.")
    private String nome;

    @NotNull(message = "Categoria é obrigatória.")
    private Categoria categoria;

    @NotBlank(message = "Marca é obrigatória.")
    private String marca;

    @NotBlank(message = "Modelo é obrigatória.")
    private String modelo;

    @NotBlank(message = "Número de serie ou imei é obrigatória.")
    private String numeroSerieImei;


    private String descricao;

    @NotNull(message = "Valor de compra é obrigatório.")
    @DecimalMin(value = "0.01", message = "Valor de compra deve ser maior que zero.")
    private BigDecimal valorCompra;

    @NotNull(message = "Quantidade é obrigatória.")
    @Min(0)
    private Integer quantidadeEstoque;

    private String fornecedor;
    private String codigoBarras;
    private String localizacaoEstoque;

}
