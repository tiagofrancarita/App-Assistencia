package br.com.franca.produto_service.domain.repository;

import br.com.franca.produto_service.domain.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository  extends JpaRepository<Produto, Long> {

    boolean existsByCodigoBarras(String codigoBarras);

}