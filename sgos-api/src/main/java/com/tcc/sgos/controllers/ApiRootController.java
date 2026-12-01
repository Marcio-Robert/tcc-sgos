package com.tcc.sgos.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Endpoint informativo na raiz (/) para verificacao rapida de disponibilidade da API.
 */
@RestController
public class ApiRootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> root() {
        Map<String, Object> endpoints = new LinkedHashMap<>();
        endpoints.put("ordens", "/api/ordens");
        endpoints.put("clientes", "/api/clientes");
        endpoints.put("usuarios", "/api/usuarios");

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("servico", "SGOS API - Sistema de Gestao de Ordens de Servico");
        body.put("status", "ONLINE");
        body.put("endpoints", endpoints);

        return ResponseEntity.ok(body);
    }
}
