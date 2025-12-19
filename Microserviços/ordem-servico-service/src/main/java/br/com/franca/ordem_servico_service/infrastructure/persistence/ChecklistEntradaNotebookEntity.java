package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "checklist_entrada_notebook")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChecklistEntradaNotebookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ordemServicoId;
    private Long clienteId;

    @Column(name = "senha_informada_criptografada")
    private String senhaInformadaCriptografada;

    private Boolean liga;
    private Boolean telaOk;
    private Boolean tecladoOk;
    private Boolean touchpadOk;
    private Boolean dobradiçasOk;
    private Boolean hdDetectado;
    private Boolean fonteOriginal;
    private String observacoes;

    private java.time.LocalDateTime dataCriacao;
}
