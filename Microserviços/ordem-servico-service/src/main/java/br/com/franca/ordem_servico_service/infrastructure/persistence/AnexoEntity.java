package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ordem_anexos", indexes = {@Index(columnList = "ordem_id")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnexoEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_arquivo", nullable = false, length = 255)
    private String nomeArquivo;

    @Column(name = "tipo_arquivo", nullable = false, length = 100)
    private String tipoArquivo;

    @Column(name = "url", nullable = false, length = 1000)
    private String url;

}