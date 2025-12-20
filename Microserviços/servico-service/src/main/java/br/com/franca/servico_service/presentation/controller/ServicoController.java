package br.com.franca.servico_service.presentation.controller;

import br.com.franca.servico_service.application.dto.*;
import br.com.franca.servico_service.application.feing.ProdutoServiceClient;
import br.com.franca.servico_service.application.mapper.ServicoMapper;
import br.com.franca.servico_service.domain.model.Servico;
import br.com.franca.servico_service.domain.usecases.ServicoUseCase;
import br.com.franca.servico_service.infrastructure.config.AuthProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/servicos")
@RequiredArgsConstructor
@Tag(name = "Serviços", description = "Gestão de Serviços - França Serviços de TI")
public class ServicoController {

    private final ServicoUseCase servicoUseCase;
    private final ProdutoServiceClient produtoServiceClient;
    private final AuthProperties authProperties;
    private final Logger log = LoggerFactory.getLogger(ServicoController.class);


    @PostMapping("/buscaFeign/ids")
    @Operation(summary = "Busca Serviços Por Ids", description = "Retorna serviços cadastrados.")
    public List<ServicoDTO> buscarPorIds(@RequestBody List<Long> ids) {
        log.info("Recebendo requisição Feign para buscar serviços pelos IDs: {}", ids);
        return servicoUseCase.buscaDtoPorIds(ids);
    }

    // Rota leve (padrão)
    @GetMapping("/{id}")
    public ResponseEntity<ServicoResponseV1> findById(@PathVariable Long id) {
        Servico servico = servicoUseCase.buscarServicoPorID(id);
        return ResponseEntity.ok(ServicoMapper.toResponseV1(servico));
    }

    // Rota agregada (opcional) que busca produtos via Feign em lote
    @GetMapping("/{id}/com-produtos")
    public ResponseEntity<ServicoResponseComProdutos> findByIdComProdutos(@PathVariable Long id) {
        Servico servico = servicoUseCase.buscarServicoPorID(id);
        List<Long> ids = servico.getPecasEnvolvidas() != null ? servico.getPecasEnvolvidas() : Collections.emptyList();

        List<ProdutoResponse> produtos = Collections.emptyList();
        if (!ids.isEmpty()) {
            try {
                produtos = produtoServiceClient.buscarProdutosPorIds(ids, authProperties.getInternalApiKey());
            } catch (Exception e) {
                // Log, métricas e fallback (retorna sem produtos)
                log.warn("Erro ao consultar product-service para ids {}: {}", ids, e.getMessage());
                produtos = Collections.emptyList();
            }
        }//produtos = produtoServiceClient.buscarProdutosPorIds
        return ResponseEntity.ok(ServicoMapper.toComProdutos(servico, produtos));
    }


    @PostMapping("/cadastrarServico")
    @Operation(summary = "Cadastro de Serviços", description = "Cadastro de serviços")
    public ResponseEntity<ServicoResponse> cadastrarServico(@Valid @RequestBody ServicoRequest dto) {
        // Converte DTO em entidade
        var servico = ServicoMapper.toEntity(dto);
        // Salva no banco
        servico = servicoUseCase.cadastrarServico(servico);
        // Retorna response com produtos detalhados (trata falha no Feign)
        return ResponseEntity.ok(ServicoMapper.toResponse(servico, produtoServiceClient, authProperties.getInternalApiKey()));
    }

    @GetMapping("buscarServicoPorID/{id}")
    @Operation(summary = "Buscar serviço por id", description = "Retorna clientes existentes")
    public ResponseEntity<ServicoResponse> buscarServicoPorID(@PathVariable Long id) {
        var servico = servicoUseCase.buscarServicoPorID(id);
        return ResponseEntity.ok(ServicoMapper.toResponse(servico, produtoServiceClient, authProperties.getInternalApiKey()));
    }

    @GetMapping("/listarTodosServicos")
    @Operation(summary = "Listagem de todos os serviços cadastrados", description = "Retorna todos os serviços")
    public ResponseEntity<List<ServicoResponse>> listarTodosServicos() {
        var list = servicoUseCase.listarServicosCadastrados()
                .stream()
                .map(s -> ServicoMapper.toResponse(s, produtoServiceClient, authProperties.getInternalApiKey()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @PutMapping("atualizarServicoPorID/{id}")
    @Operation(summary = "Atualiza serviços", description = "Atualiza serviços")
    public ResponseEntity<ServicoResponse> atualizarServicoPorID(@PathVariable Long id, @Valid @RequestBody ServicoRequest dto) {
        var servico = ServicoMapper.toEntity(dto);
        servico = servicoUseCase.atualizarServico(id, servico);
        return ResponseEntity.ok(ServicoMapper.toResponse(servico, produtoServiceClient, authProperties.getInternalApiKey()));
    }

    @PatchMapping("inativarServicoPorID/{id}")
    @Operation(summary = "Inativa um Serviço", description = "Inativa Serviço")
    public ResponseEntity<ServicoResponse> inativarServicoPorID(@PathVariable Long id) {
        var servico = servicoUseCase.inativarServico(id);
        return ResponseEntity.ok(ServicoMapper.toResponse(servico, produtoServiceClient, authProperties.getInternalApiKey()));
    }

    @PatchMapping("ativarServicoPorID/{id}")
    @Operation(summary = "Ativa um Serviço", description = "Ativa Serviço")
    public ResponseEntity<ServicoResponse> ativarServicoPorID(@PathVariable Long id) {
        var servico = servicoUseCase.ativarServico(id);
        return ResponseEntity.ok(ServicoMapper.toResponse(servico, produtoServiceClient, authProperties.getInternalApiKey()));
    }
}