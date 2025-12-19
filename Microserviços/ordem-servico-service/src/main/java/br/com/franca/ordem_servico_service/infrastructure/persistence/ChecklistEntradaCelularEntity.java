package br.com.franca.ordem_servico_service.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "checklist_entrada_celular")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChecklistEntradaCelularEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ordemServicoId; // pode ser null no início

    private Long clienteId;

    // senha armazenada criptografada
    @Column(name = "senha_informada_criptografada")
    private String senhaInformadaCriptografada;

    // estado físico / flags
    private Boolean telaTrincada;
    private Boolean telaQuebrada;
    private Boolean botoesFuncionando;
    private Boolean cameraOk;
    private Boolean liga;
    private Boolean vibracao;
    private Boolean audioOk;

    // bateria / carregamento
    private Boolean carrega;

    private String observacoes;

    private LocalDateTime dataCriacao;
}
