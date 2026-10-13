package com.tcc.sgos.repositories;

import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Integer> {

    List<OrdemServico> findByStatus(StatusOrdem status);

    List<OrdemServico> findByClienteId(Integer clienteId);

    List<OrdemServico> findByTecnicoId(Integer tecnicoId);

    List<OrdemServico> findAllByOrderByDataAberturaDesc();
}
