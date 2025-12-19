package br.com.franca.ordem_servico_service.domain.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Anexo {

    private Long id;
    private String nomeArquivo;
    private String tipoArquivo;
    private String url;

}
