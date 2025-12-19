package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "pos_checklist_celular")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PosChecklistCelularEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ordemServicoId;

    private Boolean liga;
    private Boolean touch;
    private Boolean audio;
    private Boolean microfone;
    private Boolean wifi;
    private Boolean redeMovel;
    private Boolean cameraFrontal;
    private Boolean cameraTraseira;
    private Boolean sensorProximidade;
    private String observacoes;

    private LocalDateTime dataTeste;
}
