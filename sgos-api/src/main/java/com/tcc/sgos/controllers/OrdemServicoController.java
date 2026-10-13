package com.tcc.sgos.controllers;

import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
import com.tcc.sgos.dtos.StatusUpdateDTO;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.services.OrdemServicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador RESTful responsavel pela exposicao dos endpoints de Ordem de Servico.
 * Implementa o isolamento em camadas e a semantica estrita dos verbos HTTP (Richardson Nivel 2).
 */
@RestController
@RequestMapping("/api/ordens")
@CrossOrigin(origins = "*")
public class OrdemServicoController {

    private final OrdemServicoService ordemServicoService;

    public OrdemServicoController(OrdemServicoService ordemServicoService) {
        this.ordemServicoService = ordemServicoService;
    }

    /**
     * Endpoint GET /api/ordens
     * Recupera a listagem completa de ordens de servico com dados agregados em JSON.
     */
    @GetMapping
    public ResponseEntity<List<OrdemServico>> listarTodas() {
        List<OrdemServico> ordens = ordemServicoService.listarTodas();
        return ResponseEntity.ok(ordens);
    }

    /**
     * Endpoint GET /api/ordens/{id}
     * Recupera os detalhes de uma ordem de servico especifica por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrdemServico> buscarPorId(@PathVariable Integer id) {
        OrdemServico os = ordemServicoService.buscarPorId(id);
        return ResponseEntity.ok(os);
    }

    /**
     * Endpoint POST /api/ordens
     * Registra uma nova ordem de servico a partir do payload JSON recebido.
     */
    @PostMapping
    public ResponseEntity<OrdemServico> criar(@RequestBody OrdemServicoRequestDTO dto) {
        OrdemServico novaOrdem = ordemServicoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaOrdem);
    }

    /**
     * Endpoint PUT /api/ordens/{id}/status
     * Atualiza o estado da ordem no fluxo de atendimento corporativo.
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<OrdemServico> atualizarStatus(
            @PathVariable Integer id,
            @RequestBody StatusUpdateDTO dto) {
        OrdemServico osAtualizada = ordemServicoService.atualizarStatus(id, dto.getStatus());
        return ResponseEntity.ok(osAtualizada);
    }
}
