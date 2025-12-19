package br.com.franca.servico_service.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ServicoDTO {

    private Long id;
    private String nome;
    private BigDecimal valorMaodeObra;

}