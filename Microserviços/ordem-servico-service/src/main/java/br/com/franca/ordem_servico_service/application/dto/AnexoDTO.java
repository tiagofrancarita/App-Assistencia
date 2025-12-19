package br.com.franca.ordem_servico_service.application.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnexoDTO {

    private Long id;
    private String nomeArquivo;
    private String tipoArquivo;
    private String url;

}