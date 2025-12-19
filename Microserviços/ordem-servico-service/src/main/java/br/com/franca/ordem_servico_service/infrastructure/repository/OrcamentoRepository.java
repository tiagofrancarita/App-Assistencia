package br.com.franca.ordem_servico_service.infrastructure.repository;

import br.com.franca.ordem_servico_service.domain.model.Orcamento;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrcamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrcamentoRepository extends JpaRepository<OrcamentoEntity, Long> {
}
