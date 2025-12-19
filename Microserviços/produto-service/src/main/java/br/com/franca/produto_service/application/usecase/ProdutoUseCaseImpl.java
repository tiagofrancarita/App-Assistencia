package br.com.franca.produto_service.application.usecase;

import br.com.franca.produto_service.domain.model.Produto;
import br.com.franca.produto_service.domain.repository.ProdutoRepository;
import br.com.franca.produto_service.domain.usecases.ProdutoUseCase;
import br.com.franca.produto_service.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProdutoUseCaseImpl implements ProdutoUseCase {

    private final ProdutoRepository produtoRepository;
    private static final BigDecimal MARGEM_LUCRO = new BigDecimal("0.30");


    @Override
    public Produto cadastrar(Produto produto) {

        log.info("Iniciando cadastro do produto: {}", produto.getId());

        try {
            log.info("Iniciando validação do produto: {}", produto.getId());
            validarProduto(produto, false);
            log.info("Produto validado com sucesso: {}", produto.getId());

            log.info("Iniciando cálculo do valor de venda para o produto: {}", produto.getId());
            BigDecimal valorVenda = null;
            try {
                valorVenda = calcularValorVenda(produto.getValorCompra());
                produto.setValorVenda(valorVenda);
                log.info("Cálculo de valor de venda concluído. ValorVenda: {}", valorVenda);
            } catch (Exception e) {
                log.error("Falha ao calcular valor de venda para o produto ID {}. ValorCompra: {}", produto.getId(), produto.getValorCompra(), e);
                throw e;
            }

            Produto produtoSalvo = produtoRepository.save(produto);
            log.info("Produto cadastrado com sucesso. ID: {}", produtoSalvo.getId());
            return produtoSalvo;

        } catch (IllegalArgumentException e) {
            log.warn("Falha ao cadastrar produto ID {}: {}", produto.getId(), e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao cadastrar produto ID {}.", produto.getId(), e);
            throw new RuntimeException("Erro interno ao cadastrar produto.", e);
        }
    }

    @Override
    public Produto atualizar(Long id, Produto produto) {

        log.info("Iniciando atualização do produto ID: {}", id);

        try {
            log.info("Buscando produto existente...");
            Produto existente = buscarPorId(id);
            log.info("Produto encontrado: {}", existente);

            log.info("Validando produto atualizado...");
            validarProduto(produto, true);
            log.info("Validação do produto concluída.");

            log.info("Calculando valor de venda...");
            BigDecimal valorVenda = calcularValorVenda(produto.getValorCompra());
            produto.setValorVenda(valorVenda);
            log.info("Valor de venda atualizado: {}", valorVenda);

            produto.setId(existente.getId());
            Produto atualizado = produtoRepository.save(produto);
            log.info("Produto atualizado com sucesso. ID: {}", atualizado.getId());

            return atualizado;

        } catch (ResourceNotFoundException e) {
            log.warn("Produto não encontrado para atualização. ID: {}", id);
            throw e;
        } catch (IllegalArgumentException e) {
            log.warn("Falha ao atualizar produto ID {}: {}", id, e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao atualizar produto ID " + id, e);
            throw new RuntimeException("Erro interno ao atualizar produto.", e);
        }
    }

    @Override
    public Produto buscarPorId(Long id) {
        log.info("Buscando produto por ID: {}", id);

        try {
            Produto produto = produtoRepository.findById(id)
                    .orElseThrow(() -> {
                        log.warn("Produto não encontrado ID: {}", id);
                        return new ResourceNotFoundException("Produto não encontrado.");
                    });
            log.info("Produto encontrado: {}", produto);
            return produto;
        } catch (Exception e) {
            log.error("Erro ao buscar produto ID " + id, e);
            throw e;
        }
    }

    @Override
    public List<Produto> listarTodos() {
        log.info("Listando todos os produtos...");
        try {
            List<Produto> produtos = produtoRepository.findAll();
            log.info("Total de produtos encontrados: {}", produtos.size());
            return produtos;
        } catch (Exception e) {
            log.error("Erro ao listar produtos", e);
            throw new RuntimeException("Erro interno ao listar produtos.", e);
        }
    }

    @Override
    public void deletar(Long id) {
        log.info("Iniciando deleção do produto ID: {}", id);

        try {
            Produto existente = buscarPorId(id); // Se não encontrado, vai para o catch
            log.info("Produto encontrado para deleção: {}", existente);

            produtoRepository.delete(existente);
            log.info("Produto deletado com sucesso. ID: {}", id);

        } catch (ResourceNotFoundException e) {
            log.warn("Produto não encontrado para deleção. ID: {}", id);
            throw e;
        } catch (Exception e) {
            log.error("Erro inesperado ao deletar produto ID " + id, e);
            throw new RuntimeException("Erro interno ao deletar produto.", e);
        }
    }

    @Override
    public Optional<Produto> buscarPorIdOptional(Long id) {
        log.info("Buscando produto por ID: {}", id);

        try {
            Optional<Produto> produtoOpt = produtoRepository.findById(id);
            if (produtoOpt.isPresent()) {
                log.info("Produto encontrado: {}", produtoOpt.get());
            } else {
                log.info("Produto não encontrado ID: {}", id);
            }
            return produtoOpt;
        } catch (Exception e) {
            log.error("Erro ao buscar produto (Optional) ID " + id, e);
            throw new RuntimeException("Erro interno ao buscar produto.", e);
        }
    }

    private void validarProduto(Produto produto, boolean isAtualizacao) {
        log.info("Iniciando validação detalhada do produto: {}", produto);

        if (produto == null) {
            log.error("Produto nulo detectado durante validação.");
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }

        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            log.error("Nome do produto inválido: '{}'", produto.getNome());
            throw new IllegalArgumentException("Nome do produto é obrigatório.");
        }

        if (produto.getValorCompra() == null || produto.getValorCompra().compareTo(BigDecimal.ZERO) <= 0) {
            log.error("Valor de compra inválido: {}", produto.getValorCompra());
            throw new IllegalArgumentException("Valor de compra deve ser maior que zero.");
        }

        if (!isAtualizacao && produto.getCodigoBarras() != null &&
                produtoRepository.existsByCodigoBarras(produto.getCodigoBarras())) {
            log.error("Código de barras duplicado detectado: {}", produto.getCodigoBarras());
            throw new IllegalArgumentException("Já existe um produto com este código de barras.");
        }

        log.info("Validação detalhada do produto concluída com sucesso.");
    }

    private BigDecimal calcularValorVenda(BigDecimal valorCompra) {
        log.info("Iniciando cálculo do valor de venda. ValorCompra: {}", valorCompra);

        if (valorCompra == null) {
            log.error("Valor de compra nulo detectado durante cálculo de valor de venda.");
            throw new IllegalArgumentException("Valor de compra não pode ser nulo.");
        }

        BigDecimal valorVenda = valorCompra.add(valorCompra.multiply(MARGEM_LUCRO)).setScale(2);
        log.info("Cálculo de valor de venda concluído com sucesso. ValorVenda: {}", valorVenda);
        return valorVenda;
    }
}
