package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pos_checklist_notebook")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PosChecklistNotebookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ordemServicoId;

    private Boolean boot;
    private Boolean rede;
    private Boolean usb;
    private Boolean hdOk;
    private Boolean teclado;
    private Boolean webcam;
    private Boolean audio;
    private String observacoes;

    private LocalDateTime dataTeste;
}
