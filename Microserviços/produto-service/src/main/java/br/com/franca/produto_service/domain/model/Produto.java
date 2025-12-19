package br.com.franca.produto_service.domain.model;

import br.com.franca.produto_service.domain.enums.Categoria;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "produtos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome do produto é obrigatório.")
    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Categoria categoria;

    @NotBlank(message = "Marca é obrigatória.")
    private String marca;

    @NotBlank(message = "modelo é obrigatória.")
    private String modelo;

    @NotBlank(message = "numero de serie / imei é obrigatória.")
    private String numeroSerieImei;

    @Size(max = 500, message = "Descrição pode ter no máximo 500 caracteres.")
    private String descricao;

    @DecimalMin(value = "0.0", inclusive = false, message = "Valor de compra deve ser maior que zero.")
    @Digits(integer = 10, fraction = 2)
    @Column(nullable = false)
    private BigDecimal valorCompra;

    @Digits(integer = 10, fraction = 2)
    private BigDecimal valorVenda;

    @Min(value = 0, message = "Quantidade em estoque não pode ser negativa.")
    private Integer quantidadeEstoque;

    private String fornecedor;
    private String codigoBarras;
    private String localizacaoEstoque;

}
