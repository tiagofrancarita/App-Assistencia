package br.com.franca.ordem_servico_service.infrastructure.repository;

import br.com.franca.ordem_servico_service.domain.enums.StatusOrdemServico;
import br.com.franca.ordem_servico_service.infrastructure.persistence.OrdemServicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrdemServicoJpaRepository extends JpaRepository<OrdemServicoEntity, Long> {

    List<OrdemServicoEntity> findByClienteId(Long clienteId);
    long countByStatusIn(List<StatusOrdemServico> status);


}