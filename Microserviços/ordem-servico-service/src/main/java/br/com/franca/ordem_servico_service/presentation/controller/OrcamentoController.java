package br.com.franca.ordem_servico_service.presentation.controller;

import br.com.franca.ordem_servico_service.application.dto.OrcamentoRequest;
import br.com.franca.ordem_servico_service.application.dto.OrcamentoResponse;
import br.com.franca.ordem_servico_service.application.dto.OrcamentoStatusUpdateRequest;
import br.com.franca.ordem_servico_service.application.usecases.OrcamentoUsecaseImpl;
import br.com.franca.ordem_servico_service.infrastructure.repository.OrcamentoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/orcamentos")
@Validated
public class OrcamentoController {

    //private final OrcamentoUseCase orcamentoUseCase;
    private final OrcamentoUsecaseImpl orcamentoUsecaseImpl;

    public OrcamentoController(OrcamentoUsecaseImpl orcamentoUsecaseImpl) {
        this.orcamentoUsecaseImpl = orcamentoUsecaseImpl;
    }

    @PostMapping("/criarOrcamento")
    public ResponseEntity<OrcamentoResponse> criarOrcamento(@Valid @RequestBody OrcamentoRequest request) {
        log.info("Recebendo requisição para criar orçamento");
        OrcamentoResponse response = orcamentoUsecaseImpl.criarOrcamento(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/listarOrcamentos")
    public ResponseEntity<List<OrcamentoResponse>> listarOrcamentos() {
        log.info("Recebendo requisição para listar orçamentos");
        List<OrcamentoResponse> responseList = orcamentoUsecaseImpl.listarOrcamentos();
        return ResponseEntity.ok(responseList);
    }

    @GetMapping("/buscarOrcamentoPorId/{id}")
    public ResponseEntity<OrcamentoResponse> buscarOrcamentoPorId(@PathVariable Long id) {
        log.info("Recebendo requisição para buscar orçamento por id {}", id);
        OrcamentoResponse response = orcamentoUsecaseImpl.buscarOrcamentoPorId(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/atualizarStatus/{id}/status")
    public ResponseEntity<OrcamentoResponse> atualizarStatus(@PathVariable Long id,
                                                             @RequestBody OrcamentoStatusUpdateRequest statusRequest) {
        log.info("Recebendo requisição para atualizar status do orçamento {}", id);
        OrcamentoResponse response = orcamentoUsecaseImpl.atualizarOrcamento(id, statusRequest);
        return ResponseEntity.ok(response);
    }
}
