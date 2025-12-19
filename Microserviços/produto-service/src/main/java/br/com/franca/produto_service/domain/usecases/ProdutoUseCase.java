package br.com.franca.produto_service.domain.usecases;

import br.com.franca.produto_service.domain.model.Produto;
import java.util.List;
import java.util.Optional;

public interface ProdutoUseCase {

    Produto cadastrar(Produto produto);
    Produto atualizar(Long id, Produto produto);
    Produto buscarPorId(Long id);
    List<Produto> listarTodos();
    void deletar(Long id);
    Optional<Produto> buscarPorIdOptional(Long id);

}
