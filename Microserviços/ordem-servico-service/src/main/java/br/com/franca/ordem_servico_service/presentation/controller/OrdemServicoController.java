package br.com.franca.ordem_servico_service.presentation.controller;

import br.com.franca.ordem_servico_service.application.dto.ClienteDTO;
import br.com.franca.ordem_servico_service.application.dto.OrdemRequest;
import br.com.franca.ordem_servico_service.application.dto.ServicoDTO;
import br.com.franca.ordem_servico_service.domain.model.Anexo;
import br.com.franca.ordem_servico_service.domain.model.OrdemServico;
import br.com.franca.ordem_servico_service.domain.model.OrdemServicoItem;
import br.com.franca.ordem_servico_service.domain.usecases.OrdemServicoUseCase;
import br.com.franca.ordem_servico_service.exceptions.ResourceNotFoundException;
import br.com.franca.ordem_servico_service.infrastructure.config.ApiError;
import br.com.franca.ordem_servico_service.infrastructure.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequestMapping("/ordens")
@RequiredArgsConstructor
@Validated
public class OrdemServicoController {

    private final OrdemServicoUseCase ordemServicoUseCase;
    private final FileStorageService fileStorageService;

    @GetMapping("/clientes/ids")
    public ResponseEntity<List<ClienteDTO>> buscarClientesPorIds(@RequestParam List<Long> ids) {
        List<ClienteDTO> clientes = ordemServicoUseCase.buscarClientesPorIds(ids);
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/servicos/ids")
    public ResponseEntity<List<ServicoDTO>> buscarServicoPorIDs(@RequestParam List<Long> ids) {
        List<ServicoDTO> servicos = ordemServicoUseCase.buscarServicosPorIds(ids);
        return ResponseEntity.ok(servicos);
    }

    @PostMapping("/cadastrarOS")
    public ResponseEntity<?> cadastrarOS(@RequestBody @Validated OrdemRequest ordemRequest) {

        String traceId = UUID.randomUUID().toString();
        log.info("[OS][CREATE][START] traceId={} clienteId={}", traceId, ordemRequest.getClienteId());

        try {
            OrdemServico ordem = OrdemServico.builder()
                    .clienteId(ordemRequest.getClienteId())
                    .servicosIds(ordemRequest.getServicosIds())
                    .itens(ordemRequest.getItens().stream()
                            .map(i -> OrdemServicoItem.builder()
                                    .produtoId(i.getProdutoId())
                                    .quantidade(i.getQuantidade())
                                    .valorUnitario(i.getValorUnitario())
                                    .build())
                            .toList())
                    .dataAgendamento(ordemRequest.getDataAgendamento())
                    .prazoConclusao(ordemRequest.getPrazoConclusao())
                    .tempoExecucaoEstimado(ordemRequest.getTempoExecucaoEstimado())
                    .descontosAplicados(ordemRequest.getDescontosAplicados())
                    .acrescimos(ordemRequest.getAcrescimos())
                    .observacoes(ordemRequest.getObservacoes())
                    .build();

            var saved = ordemServicoUseCase.cadastrar(ordem);

            log.info("[OS][CREATE][SUCCESS] traceId={} osId={}", traceId, saved.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        } catch (IllegalArgumentException ex) {
            log.warn("[OS][CREATE][VALIDATION] traceId={} message={}", traceId, ex.getMessage());
            return ResponseEntity.badRequest().body(new ApiError(traceId, 400, "Erro de validação", ex.getMessage()));
        } catch (Exception ex) {
            log.error("[OS][CREATE][ERROR] traceId={} clienteId={}", traceId, ordemRequest.getClienteId(), ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiError(traceId, 500, "Erro interno", "Erro inesperado"));
        }
    }

    @GetMapping("buscarOsID/{id}")
    public ResponseEntity<?> buscarOsID(@PathVariable Long id) {
        log.info("Controller: GET /ordens/{} ", id);
        return ResponseEntity.ok(ordemServicoUseCase.buscarPorId(id));
    }

    @GetMapping("/listarTodasOs")
    public ResponseEntity<?> listarTodasOs() {
        log.info("Controller: GET /ordens");
        return ResponseEntity.ok(ordemServicoUseCase.listarTodas());
    }

    @PutMapping("/atualizarOsPorID/{id}")
    public ResponseEntity<?> atualizarOsPorID(
            @PathVariable Long id,
            @RequestBody @Validated OrdemRequest ordemRequest
    ) {

        String traceId = UUID.randomUUID().toString();

        log.info(
                "[OS][UPDATE][START] traceId={} osId={} clienteId={}",
                traceId,
                id,
                ordemRequest.getClienteId()
        );

        try {

            OrdemServico ordem = OrdemServico.builder()
                    .clienteId(ordemRequest.getClienteId())
                    .servicosIds(ordemRequest.getServicosIds())
                    .dataAgendamento(ordemRequest.getDataAgendamento())
                    .prazoConclusao(ordemRequest.getPrazoConclusao())
                    .tempoExecucaoEstimado(ordemRequest.getTempoExecucaoEstimado())
                    .descontosAplicados(ordemRequest.getDescontosAplicados())
                    .acrescimos(ordemRequest.getAcrescimos())
                    .observacoes(ordemRequest.getObservacoes())
                    .build();

            OrdemServico ordemAtualizada = ordemServicoUseCase.atualizar(id, ordem);

            log.info(
                    "[OS][UPDATE][SUCCESS] traceId={} osId={}",
                    traceId,
                    ordemAtualizada.getId()
            );

            return ResponseEntity.ok(ordemAtualizada);

        } catch (IllegalArgumentException ex) {

            log.warn(
                    "[OS][UPDATE][VALIDATION_ERROR] traceId={} osId={} message={}",
                    traceId,
                    id,
                    ex.getMessage()
            );

            return ResponseEntity
                    .badRequest()
                    .body(new ApiError(
                            traceId,
                            HttpStatus.BAD_REQUEST.value(),
                            "Erro de validação",
                            ex.getMessage()
                    ));

        } catch (ResourceNotFoundException ex) {

            log.warn(
                    "[OS][UPDATE][NOT_FOUND] traceId={} osId={}",
                    traceId,
                    id
            );

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ApiError(
                            traceId,
                            HttpStatus.NOT_FOUND.value(),
                            "Recurso não encontrado",
                            ex.getMessage()
                    ));

        } catch (Exception ex) {

            log.error(
                    "[OS][UPDATE][ERROR] traceId={} osId={}",
                    traceId,
                    id,
                    ex
            );

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiError(
                            traceId,
                            HttpStatus.INTERNAL_SERVER_ERROR.value(),
                            "Erro interno ao atualizar OS",
                            "Erro inesperado, tente novamente"
                    ));
        }
    }

    @PatchMapping("alterarStatusOs/{id}/status")
    public ResponseEntity<?> alterarStatusOs(@PathVariable Long id, @RequestParam String novoStatus, @RequestParam String usuario, @RequestParam(required = false) String observacao) {
        log.info("Controller: PATCH /ordens/{}/status novoStatus={}", id, novoStatus);
        return ResponseEntity.ok(ordemServicoUseCase.alterarStatus(id, novoStatus, usuario, observacao));
    }

    @PostMapping("uploadAnexo/{id}/anexos")
    public ResponseEntity<?> uploadAnexo(@PathVariable Long id, @RequestParam("file") MultipartFile file) {
        log.info("Controller: POST /ordens/{}/anexos nomeArquivo={}", id, file.getOriginalFilename());
        String url = fileStorageService.store(file, id);
        var anexo = Anexo.builder()
                .nomeArquivo(file.getOriginalFilename())
                .tipoArquivo(file.getContentType())
                .url(url)
                .build();
        var updated = ordemServicoUseCase.adicionarAnexo(id, anexo);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("registrarPagamento/{id}/pagamento")
    public ResponseEntity<?> registrarPagamento(@PathVariable Long id, @RequestParam String formaPagamento, @RequestParam boolean foiPago) {
        log.info("Controller: PATCH /ordens/{}/pagamento formaPagamento={} foiPago={}", id, formaPagamento, foiPago);
        return ResponseEntity.ok(ordemServicoUseCase.registrarPagamento(id, formaPagamento, foiPago));
    }
}