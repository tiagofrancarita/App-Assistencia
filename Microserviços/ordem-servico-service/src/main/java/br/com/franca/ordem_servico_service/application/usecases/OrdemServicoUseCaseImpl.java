package br.com.franca.ordem_servico_service.application.usecases;

import br.com.franca.ordem_servico_service.application.dto.ClienteDTO;
import br.com.franca.ordem_servico_service.application.dto.ProdutoDTO;
import br.com.franca.ordem_servico_service.application.dto.ServicoDTO;
import br.com.franca.ordem_servico_service.application.feign.ClienteServiceClient;
import br.com.franca.ordem_servico_service.application.feign.ProdutoServiceClient;
import br.com.franca.ordem_servico_service.application.feign.ServicoServiceClient;
import br.com.franca.ordem_servico_service.application.mapper.OrdemServicoMapper;
import br.com.franca.ordem_servico_service.domain.enums.FormaPagamento;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import br.com.franca.ordem_servico_service.domain.model.Anexo;
import br.com.franca.ordem_servico_service.domain.model.OrdemServico;
import br.com.franca.ordem_servico_service.domain.model.OrdemServicoItem;
import br.com.franca.ordem_servico_service.domain.usecases.OrdemServicoUseCase;
import br.com.franca.ordem_servico_service.exceptions.ClienteNotFoundException;
import br.com.franca.ordem_servico_service.exceptions.ProdutoNotFoundException;
import br.com.franca.ordem_servico_service.exceptions.ResourceNotFoundException;
import br.com.franca.ordem_servico_service.exceptions.ServicoNotFoundException;
import br.com.franca.ordem_servico_service.infrastructure.config.AuthProperties;
import br.com.franca.ordem_servico_service.infrastructure.persistence.AnexoEntity;
import br.com.franca.ordem_servico_service.infrastructure.persistence.HistoricoStatusEntity;
import br.com.franca.ordem_servico_service.infrastructure.repository.OrdemServicoJpaRepository;
import br.com.franca.ordem_servico_service.infrastructure.storage.FileStorageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrdemServicoUseCaseImpl implements OrdemServicoUseCase {

    private final OrdemServicoJpaRepository ordemServicoJpaRepository;
    private final OrdemServicoMapper ordemServicoMapper;
    private final ClienteServiceClient clienteServiceClient;
    private final ServicoServiceClient servicoServiceClient;
    private final ProdutoServiceClient produtoServiceClient;
    private final FileStorageService fileStorageService;
    private final AuthProperties authProperties;

    public List<ClienteDTO> buscarClientesPorIds(List<Long> ids) {
        log.info("Buscando clientes via Feign pelos IDs: {}", ids);
        List<ClienteDTO> clientes = clienteServiceClient.buscarPorIds(ids, authProperties.getInternalApiKey());
        log.info("Clientes retornados: {}", clientes.size());
        return clientes;
    }

    @Override
    public List<ServicoDTO> buscarServicosPorIds(List<Long> ids) {
        return List.of();
    }

    @Override
    @Transactional
    public OrdemServico cadastrar(OrdemServico ordem) {

        log.info("INÍCIO cadastro OS - clienteId={}", ordem.getClienteId());

        // =========================
        // 1. VALIDAR CLIENTE
        // =========================
        if (ordem.getClienteId() == null) {
            log.error("clienteId é obrigatório");
            throw new IllegalArgumentException("clienteId é obrigatório");
        }

        var clientes = clienteServiceClient.buscarPorIds(List.of(ordem.getClienteId()),authProperties.getInternalApiKey());
        if (clientes == null || clientes.isEmpty()) {
            log.error("Cliente não encontrado - id={}", ordem.getClienteId());
            throw new ClienteNotFoundException("Cliente não encontrado: " + ordem.getClienteId());
        }

        // =========================
        // 2. VALIDAR SERVIÇOS
        // =========================
        if (ordem.getServicosIds() == null || ordem.getServicosIds().isEmpty()) {
            log.error("Nenhum serviço informado");
            throw new IllegalArgumentException("Ao menos um serviço deve ser informado");
        }

        var servicos = servicoServiceClient.buscarPorIds(ordem.getServicosIds());
        if (servicos == null || servicos.size() != ordem.getServicosIds().size()) {
            log.error("Serviço inválido informado - ids={}", ordem.getServicosIds());
            throw new ServicoNotFoundException("Algum serviço informado não existe");
        }

        // =========================
        // 3. VALIDAR ITENS / PRODUTOS
        // =========================
        if (ordem.getItens() == null || ordem.getItens().isEmpty()) {
            log.error("OS sem produtos");
            throw new IllegalArgumentException("A OS precisa ter ao menos 1 item (produto)");
        }

        Set<Long> produtosIdsUnicos = ordem.getItens().stream()
                .map(OrdemServicoItem::getProdutoId)
                .collect(Collectors.toSet());

        List<ProdutoDTO> produtos;
        try {
            produtos = produtoServiceClient.buscarProdutosPorIds(new ArrayList<>(produtosIdsUnicos),authProperties.getInternalApiKey());
        } catch (Exception e) {
            log.error("Erro ao consultar produto-service: {}", e.getMessage(), e);
            throw new RuntimeException("produto-service indisponível");
        }

        if (produtos == null || produtos.size() != produtosIdsUnicos.size()) {
            log.error("Produto inválido informado - ids={}", produtosIdsUnicos);
            throw new ProdutoNotFoundException("Algum produto informado não existe");
        }

        Map<Long, ProdutoDTO> produtoMap = produtos.stream()
                .collect(Collectors.toMap(ProdutoDTO::getId, p -> p));

        // =========================
        // 4. CALCULAR TOTAL AUTOMÁTICO
        // =========================
        BigDecimal valorTotal = BigDecimal.ZERO;

        for (OrdemServicoItem item : ordem.getItens()) {

            if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
                log.error("Quantidade inválida para produto {}", item.getProdutoId());
                throw new IllegalArgumentException("Quantidade inválida do produto");
            }

            ProdutoDTO produto = produtoMap.get(item.getProdutoId());
            if (produto == null) {
                log.error("Produto não encontrado no retorno - id={}", item.getProdutoId());
                throw new ProdutoNotFoundException("Produto não encontrado: " + item.getProdutoId());
            }

            if (produto.getValorVenda() == null || produto.getValorVenda().compareTo(BigDecimal.ZERO) <= 0) {
                log.error("Produto sem valor de venda cadastrado - id={}", produto.getId());
                throw new IllegalArgumentException("Produto sem valor de venda cadastrado");
            }

            item.setValorUnitario(produto.getValorVenda());

            BigDecimal totalItem = item.getValorUnitario()
                    .multiply(BigDecimal.valueOf(item.getQuantidade()))
                    .setScale(2, RoundingMode.HALF_UP);

            item.setValorTotal(totalItem);
            valorTotal = valorTotal.add(totalItem);
        }

        // =========================
        // 5. APLICAR ACRÉSCIMOS / DESCONTOS
        // =========================
        if (ordem.getAcrescimos() != null) {
            valorTotal = valorTotal.add(ordem.getAcrescimos());
        }

        if (ordem.getDescontosAplicados() != null) {
            valorTotal = valorTotal.subtract(ordem.getDescontosAplicados());
        }

        ordem.setValorTotal(valorTotal);

        // =========================
        // 6. STATUS + AUDITORIA
        // =========================
        ordem.setStatus(StatusOrdemServico.ABERTA.name());
        ordem.setDataUltimaAtualizacao(LocalDateTime.now());

        // =========================
        // 7. PERSISTÊNCIA
        // =========================
        var entity = ordemServicoMapper.toEntity(ordem);
        var saved = ordemServicoJpaRepository.save(entity);

        log.info("OS cadastrada com sucesso - ID={}", saved.getId());

        return ordemServicoMapper.toDomain(saved);
    }

    @Override
    @Transactional
    public OrdemServico atualizar(Long id, OrdemServico ordemAtualizada) {

        log.info("[OS][UPDATE][START] Iniciando atualização da OS id={}", id);

        var existente = ordemServicoJpaRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("[OS][UPDATE][NOT_FOUND] Ordem não encontrada id={}", id);
                    return new ResourceNotFoundException("Ordem não encontrada: " + id);
                });

        // =========================
        // 1. PROTEGER CLIENTE
        // =========================
        if (!existente.getClienteId().equals(ordemAtualizada.getClienteId())) {
            log.warn(
                    "[OS][UPDATE][CLIENTE_TROCA_BLOQUEADA] Tentativa de troca de cliente OS id={} de {} para {}",
                    id,
                    existente.getClienteId(),
                    ordemAtualizada.getClienteId()
            );
        }

        ordemAtualizada.setId(existente.getId());
        ordemAtualizada.setClienteId(existente.getClienteId());

        // =========================
        // 2. VALIDAR SERVIÇOS
        // =========================
        if (ordemAtualizada.getServicosIds() == null || ordemAtualizada.getServicosIds().isEmpty()) {
            log.warn("[OS][UPDATE][SERVICOS_VAZIO] OS id={}", id);
            throw new IllegalArgumentException("A OS precisa ter ao menos um serviço");
        }

        var servicos = servicoServiceClient.buscarPorIds(ordemAtualizada.getServicosIds());

        if (servicos == null || servicos.size() != ordemAtualizada.getServicosIds().size()) {
            log.error(
                    "[OS][UPDATE][SERVICO_INVALIDO] OS id={}, servicosIds={}",
                    id,
                    ordemAtualizada.getServicosIds()
            );
            throw new ServicoNotFoundException("Algum serviço informado não existe");
        }

        // =========================
        // 3. VALIDAR PRODUTOS
        // =========================
        if (ordemAtualizada.getItens() == null || ordemAtualizada.getItens().isEmpty()) {
            log.warn("[OS][UPDATE][ITENS_VAZIO] OS id={}", id);
            throw new IllegalArgumentException("A OS precisa ter ao menos um item");
        }

        List<Long> produtosIds = ordemAtualizada.getItens().stream()
                .map(item -> item.getProdutoId())
                .toList();

        var produtos = produtoServiceClient.buscarProdutosPorIds(produtosIds,authProperties.getInternalApiKey());

        if (produtos == null || produtos.size() != produtosIds.size()) {
            log.error(
                    "[OS][UPDATE][PRODUTO_INVALIDO] OS id={}, produtosIds={}",
                    id,
                    produtosIds
            );
            throw new ProdutoNotFoundException("Algum produto informado não existe");
        }

        // =========================
        // 4. RECÁLCULO FINANCEIRO
        // =========================
        BigDecimal valorTotal = BigDecimal.ZERO;

        for (var item : ordemAtualizada.getItens()) {

            if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
                log.warn(
                        "[OS][UPDATE][QTD_INVALIDA] OS id={}, produtoId={}, quantidade={}",
                        id,
                        item.getProdutoId(),
                        item.getQuantidade()
                );
                throw new IllegalArgumentException("Quantidade inválida");
            }

            if (item.getValorUnitario() == null) {
                log.warn(
                        "[OS][UPDATE][VALOR_UNITARIO_NULO] OS id={}, produtoId={}",
                        id,
                        item.getProdutoId()
                );
                throw new IllegalArgumentException("Valor unitário não informado");
            }

            BigDecimal totalItem =
                    item.getValorUnitario().multiply(BigDecimal.valueOf(item.getQuantidade()));

            item.setValorTotal(totalItem);
            valorTotal = valorTotal.add(totalItem);
        }

        if (ordemAtualizada.getAcrescimos() != null) {
            valorTotal = valorTotal.add(ordemAtualizada.getAcrescimos());
            log.info(
                    "[OS][UPDATE][ACRESCIMO] OS id={}, valor={}",
                    id,
                    ordemAtualizada.getAcrescimos()
            );
        }

        if (ordemAtualizada.getDescontosAplicados() != null) {
            valorTotal = valorTotal.subtract(ordemAtualizada.getDescontosAplicados());
            log.info(
                    "[OS][UPDATE][DESCONTO] OS id={}, valor={}",
                    id,
                    ordemAtualizada.getDescontosAplicados()
            );
        }

        ordemAtualizada.setValorTotal(valorTotal);

        log.info(
                "[OS][UPDATE][VALOR_RECALCULADO] OS id={}, valorTotal={}",
                id,
                valorTotal
        );

        // =========================
        // 5. PRESERVAR CAMPOS CRÍTICOS
        // =========================
        ordemAtualizada.setStatus(existente.getStatus().name());
        ordemAtualizada.setFormaPagamento(
                existente.getFormaPagamento() == null ? null : existente.getFormaPagamento().name()
        );
        ordemAtualizada.setFoiPago(existente.isFoiPago());
        ordemAtualizada.setDataPagamento(existente.getDataPagamento());
        ordemAtualizada.setHistoricoStatus(
                ordemServicoMapper.toDomain(existente).getHistoricoStatus()
        );
        ordemAtualizada.setAnexos(
                ordemServicoMapper.toDomain(existente).getAnexos()
        );

        // =========================
        // 6. AUDITORIA
        // =========================
        ordemAtualizada.setDataUltimaAtualizacao(LocalDateTime.now());

        // =========================
        // 7. PERSISTÊNCIA
        // =========================
        var entity = ordemServicoMapper.toEntity(ordemAtualizada);

        try {
            var updated = ordemServicoJpaRepository.save(entity);

            log.info(
                    "[OS][UPDATE][SUCCESS] OS id={} atualizada com sucesso",
                    id
            );

            return ordemServicoMapper.toDomain(updated);

        } catch (Exception ex) {

            log.error(
                    "[OS][UPDATE][ERROR] Erro ao salvar OS id={}",
                    id,
                    ex
            );

            throw ex;
        }
    }

    @Override
    public OrdemServico buscarPorId(Long id) {
        log.info("INÍCIO buscarPorId id={}", id);
        return ordemServicoJpaRepository.findById(id)
                .map(ordemServicoMapper::toDomain)
                .orElseThrow(() -> {
                    log.warn("OS não encontrada id={}", id);
                    return new ResourceNotFoundException("Ordem não encontrada: " + id);
                });
    }

    @Override
    public List<OrdemServico> listarTodas() {
        log.info("INÍCIO listarTodas");
        try {
            var list = ordemServicoJpaRepository.findAll().stream().map(ordemServicoMapper::toDomain).toList();
            log.info("Total OS retornadas={}", list.size());
            return list;
        } catch (Exception e) {
            log.error("Erro ao listar OS: {}", e.getMessage(), e);
            throw new RuntimeException("Erro ao listar OS", e);
        }
    }

    @Override
    @Transactional
    public OrdemServico alterarStatus(Long id, String novoStatus, String usuario, String observacao) {
        log.info("INÍCIO alterarStatus id={} novoStatus={}", id, novoStatus);
        var entity = ordemServicoJpaRepository.findById(id).orElseThrow(() -> {
            log.warn("OS não encontrada id={}", id);
            return new ResourceNotFoundException("Ordem não encontrada: " + id);
        });

        try {
            // append historico
            var hist = HistoricoStatusEntity.builder().build().builder()
                    .status(StatusOrdemServico.valueOf(novoStatus))
                    .dataHora(LocalDateTime.now())
                    .observacao(observacao)
                    .usuario(usuario)
                    .build();
            entity.getHistoricoStatus().add(hist);
            entity.setStatus(StatusOrdemServico.valueOf(novoStatus));
            entity.setDataUltimaAtualizacao(LocalDateTime.now());
            entity.setUsuarioUltimaAtualizacao(usuario);
            var saved = ordemServicoJpaRepository.save(entity);
            log.info("Status alterado com sucesso id={} novoStatus={}", id, novoStatus);
            return ordemServicoMapper.toDomain(saved);
        } catch (IllegalArgumentException e) {
            log.warn("Status inválido informado: {}", novoStatus);
            throw new IllegalArgumentException("Status inválido: " + novoStatus);
        } catch (Exception e) {
            log.error("Erro ao alterar status id={} : {}", id, e.getMessage(), e);
            throw new RuntimeException("Erro ao alterar status", e);
        }
    }

    @Override
    @Transactional
    public OrdemServico adicionarAnexo(Long id, Anexo anexo) {
        log.info("INÍCIO adicionarAnexo OS id={}", id);
        var entity = ordemServicoJpaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ordem não encontrada: " + id));
        try {
            AnexoEntity ae = AnexoEntity.builder()
                    .nomeArquivo(anexo.getNomeArquivo())
                    .tipoArquivo(anexo.getTipoArquivo())
                    .url(anexo.getUrl())
                    .build();
            entity.getAnexos().add(ae);
            var saved = ordemServicoJpaRepository.save(entity);
            log.info("Anexo adicionado com sucesso idOrdem={} anexoUrl={}", id, anexo.getUrl());
            return ordemServicoMapper.toDomain(saved);
        } catch (Exception e) {
            log.error("Erro ao adicionar anexos id={} : {}", id, e.getMessage(), e);
            throw new RuntimeException("Erro ao adicionar anexo", e);
        }
    }

    @Override
    @Transactional
    public OrdemServico registrarPagamento(Long id, String formaPagamento, boolean foiPago) {
        log.info("INÍCIO registrarPagamento id={} formaPagamento={} foiPago={}", id, formaPagamento, foiPago);
        var entity = ordemServicoJpaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ordem não encontrada: " + id));
        try {
            entity.setFormaPagamento(FormaPagamento.valueOf(formaPagamento));
            entity.setFoiPago(foiPago);
            entity.setDataPagamento(foiPago ? LocalDateTime.now() : null);
            entity.setDataUltimaAtualizacao(LocalDateTime.now());
            var saved = ordemServicoJpaRepository.save(entity);
            log.info("Pagamento registrado id={} foiPago={}", id, foiPago);
            return ordemServicoMapper.toDomain(saved);
        } catch (IllegalArgumentException e) {
            log.warn("Forma de pagamento inválida: {}", formaPagamento);
            throw new IllegalArgumentException("Forma de pagamento inválida: " + formaPagamento);
        } catch (Exception e) {
            log.error("Erro ao registrar pagamento id={} : {}", id, e.getMessage(), e);
            throw new RuntimeException("Erro ao registrar pagamento", e);
        }
    }

    @Override
    public List<ProdutoDTO> buscarProdutosPorIds(List<Long> ids) {
        try {
            log.info("Buscando produtos via Feign pelos IDs: {}", ids);
            return produtoServiceClient.buscarProdutosPorIds(ids,authProperties.getInternalApiKey());
        } catch (Exception e) {
            log.error("Erro ao buscar produtos via Feign", e);
            throw new RuntimeException("Erro ao validar produtos");
        }
    }
}