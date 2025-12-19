package br.com.franca.ordem_servico_service.application.dto;

import lombok.*;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoDTO {

    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal valorMaodeObra;


}
