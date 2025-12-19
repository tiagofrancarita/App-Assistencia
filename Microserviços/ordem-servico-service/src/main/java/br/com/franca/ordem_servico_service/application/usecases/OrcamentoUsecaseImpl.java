package br.com.franca.ordem_servico_service.application.usecases;

import br.com.franca.ordem_servico_service.application.dto.*;
import br.com.franca.ordem_servico_service.application.feign.ClienteServiceClient;
import br.com.franca.ordem_servico_service.application.feign.ProdutoServiceClient;
import br.com.franca.ordem_servico_service.application.feign.ServicoServiceClient;
import br.com.franca.ordem_servico_service.application.mapper.OrcamentoMapper;
import br.com.franca.ordem_servico_service.domain.enums.StatusOrcamento;
import br.com.franca.ordem_servico_service.domain.model.Orcamento;
import br.com.franca.ordem_servico_service.domain.model.OrcamentoItem;
import br.com.franca.ordem_servico_service.domain.usecases.OrcamentoUseCase;
import br.com.franca.ordem_servico_service.exceptions.ClienteNotFoundException;
import br.com.franca.ordem_servico_service.exceptions.ProdutoNotFoundException;
import br.com.franca.ordem_servico_service.infrastructure.config.AuthProperties;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrcamentoEntity;
import br.com.franca.ordem_servico_service.infrastructure.repository.OrcamentoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrcamentoUsecaseImpl implements OrcamentoUseCase {

    private final OrcamentoRepository orcamentoRepository;
    private final ClienteServiceClient clienteServiceClient;
    private final ServicoServiceClient servicoServiceClient;
    private final ProdutoServiceClient produtoServiceClient;
    private final AuthProperties authProperties;


    // =========================
    // CRIAR ORÇAMENTO
    // =========================
    @Override
    @Transactional
    public OrcamentoResponse criarOrcamento(OrcamentoRequest orcamentoRequest) {

        log.info("INÍCIO criação de Orçamento - clienteId={}", orcamentoRequest.getClienteId());

        // 1. VALIDAR CLIENTE
        if (orcamentoRequest.getClienteId() == null) {
            throw new IllegalArgumentException("clienteId é obrigatório");
        }

        var clientes = clienteServiceClient.buscarPorIds(List.of(orcamentoRequest.getClienteId()),authProperties.getInternalApiKey());
        if (clientes == null || clientes.isEmpty()) {
            throw new ClienteNotFoundException("Cliente não encontrado: " + orcamentoRequest.getClienteId());
        }

        // 2. VALIDAR ITENS
        if (orcamentoRequest.getItens() == null || orcamentoRequest.getItens().isEmpty()) {
            throw new IllegalArgumentException("O orçamento precisa ter ao menos 1 item");
        }

        // 3. BUSCAR PRODUTOS
        Set<Long> produtosIdsUnicos = orcamentoRequest.getItens().stream()
                .map(OrcamentoItemRequest::getProdutoId)
                .collect(Collectors.toSet());

        List<ProdutoDTO> produtos = produtoServiceClient.buscarProdutosPorIds(new ArrayList<>(produtosIdsUnicos),authProperties.getInternalApiKey());

        if (produtos == null || produtos.size() != produtosIdsUnicos.size()) {
            throw new ProdutoNotFoundException("Algum produto informado não existe");
        }

        Map<Long, ProdutoDTO> produtoMap = produtos.stream()
                .collect(Collectors.toMap(ProdutoDTO::getId, p -> p));

        // 4. MONTAR DOMÍNIO
        Orcamento orcamento = OrcamentoMapper.toDomain(orcamentoRequest);

        // 5. CALCULAR TOTAL
        BigDecimal valorTotal = BigDecimal.ZERO;

        for (OrcamentoItem item : orcamento.getItens()) {

            ProdutoDTO produto = produtoMap.get(item.getProdutoId());
            if (produto == null) {
                throw new ProdutoNotFoundException("Produto não encontrado: " + item.getProdutoId());
            }

            item.setValorUnitario(produto.getValorVenda());

            BigDecimal totalItem = item.getValorUnitario()
                    .multiply(BigDecimal.valueOf(item.getQuantidade()))
                    .setScale(2, RoundingMode.HALF_UP);

            item.setValorTotal(totalItem);
            valorTotal = valorTotal.add(totalItem);
        }

        orcamento.setValorTotal(valorTotal);
        orcamento.setStatus(StatusOrcamento.PENDENTE);
        orcamento.setDataCriacao(LocalDateTime.now());
        orcamento.setValidade(
                orcamento.getValidade() != null
                        ? orcamento.getValidade()
                        : LocalDateTime.now().plusDays(10)
        );

        // ✅ 6. CONVERTE DOMAIN → ENTITY → SALVA → ENTITY → DOMAIN
        OrcamentoEntity entity = OrcamentoMapper.toEntity(orcamento);
        OrcamentoEntity salvo = orcamentoRepository.save(entity);
        Orcamento salvoDomain = OrcamentoMapper.toDomain(salvo);

        log.info("Orçamento criado com sucesso - ID={}", salvoDomain.getId());

        return OrcamentoMapper.toResponse(salvoDomain);
    }

    // =========================
    // LISTAR
    // =========================
    @Override
    public List<OrcamentoResponse> listarOrcamentos() {
        return orcamentoRepository.findAll()
                .stream()
                .map(OrcamentoMapper::toDomain)
                .map(OrcamentoMapper::toResponse)
                .collect(Collectors.toList());
    }

    // =========================
    // BUSCAR POR ID
    // =========================
    @Override
    public OrcamentoResponse buscarOrcamentoPorId(Long id) {

        OrcamentoEntity entity = orcamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orçamento não encontrado"));

        return OrcamentoMapper.toResponse(
                OrcamentoMapper.toDomain(entity)
        );
    }

    // =========================
    // ATUALIZAR STATUS
    // =========================
    @Override
    public OrcamentoResponse atualizarOrcamento(Long id, OrcamentoStatusUpdateRequest request) {

        OrcamentoEntity entity = orcamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Orçamento não encontrado"));

        Orcamento orcamento = OrcamentoMapper.toDomain(entity);

        if (orcamento.getValidade().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Não é possível alterar status de orçamento expirado.");
        }

        orcamento.setStatus(request.getStatus());

        if (request.getStatus() == StatusOrcamento.APROVADO) {
            orcamento.setDataAprovacao(LocalDateTime.now());
            log.info("Orçamento aprovado. Futuramente gerar OS.");
        }

        OrcamentoEntity atualizado = orcamentoRepository.save(
                OrcamentoMapper.toEntity(orcamento)
        );

        return OrcamentoMapper.toResponse(
                OrcamentoMapper.toDomain(atualizado)
        );
    }
}