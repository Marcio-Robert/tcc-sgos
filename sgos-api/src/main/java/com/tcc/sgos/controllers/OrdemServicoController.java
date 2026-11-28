package com.tcc.sgos.controllers;

import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
import com.tcc.sgos.dtos.OrdemServicoResponseDTO;
import com.tcc.sgos.dtos.StatusUpdateDTO;
import com.tcc.sgos.services.OrdemServicoService;
import jakarta.validation.Valid;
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
public class OrdemServicoController {

    private final OrdemServicoService ordemServicoService;

    public OrdemServicoController(OrdemServicoService ordemServicoService) {
        this.ordemServicoService = ordemServicoService;
    }

    /**
     * Endpoint GET /api/ordens (com filtro opcional ?status=...)
     * Recupera a listagem completa ou filtrada de ordens de servico em JSON sem credenciais.
     */
    @GetMapping
    public ResponseEntity<List<OrdemServicoResponseDTO>> listarTodas(
            @RequestParam(required = false) String status) {
        List<OrdemServicoResponseDTO> ordens = ordemServicoService.listarTodas(status);
        return ResponseEntity.ok(ordens);
    }

    /**
     * Endpoint GET /api/ordens/{id}
     * Recupera os detalhes de uma ordem de servico especifica por ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<OrdemServicoResponseDTO> buscarPorId(@PathVariable Integer id) {
        OrdemServicoResponseDTO os = ordemServicoService.buscarPorId(id);
        return ResponseEntity.ok(os);
    }

    /**
     * Endpoint POST /api/ordens
     * Registra uma nova ordem de servico a partir do payload JSON recebido.
     */
    @PostMapping
    public ResponseEntity<OrdemServicoResponseDTO> criar(@RequestBody @Valid OrdemServicoRequestDTO dto) {
        OrdemServicoResponseDTO novaOrdem = ordemServicoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaOrdem);
    }

    /**
     * Endpoint PUT /api/ordens/{id}/status
     * Atualiza o estado da ordem no fluxo de atendimento corporativo.
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<OrdemServicoResponseDTO> atualizarStatus(
            @PathVariable Integer id,
            @RequestBody @Valid StatusUpdateDTO dto) {
        OrdemServicoResponseDTO osAtualizada = ordemServicoService.atualizarStatus(id, dto.getStatus());
        return ResponseEntity.ok(osAtualizada);
    }
}
