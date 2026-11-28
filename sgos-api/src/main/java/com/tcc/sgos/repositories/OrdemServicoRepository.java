package com.tcc.sgos.repositories;

import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Integer> {

    @EntityGraph(attributePaths = {"cliente", "tecnico"})
    List<OrdemServico> findByStatus(StatusOrdem status);

    @EntityGraph(attributePaths = {"cliente", "tecnico"})
    List<OrdemServico> findByStatusOrderByDataAberturaDesc(StatusOrdem status);

    List<OrdemServico> findByClienteId(Integer clienteId);

    List<OrdemServico> findByTecnicoId(Integer tecnicoId);

    @EntityGraph(attributePaths = {"cliente", "tecnico"})
    List<OrdemServico> findAllByOrderByDataAberturaDesc();

    @EntityGraph(attributePaths = {"cliente", "tecnico"})
    Optional<OrdemServico> findWithDetailsById(Integer id);

    boolean existsByClienteId(Integer clienteId);
}
