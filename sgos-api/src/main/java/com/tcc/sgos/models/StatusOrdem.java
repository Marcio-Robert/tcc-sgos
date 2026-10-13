package com.tcc.sgos.models;

/**
 * Define a maquina de estados do ciclo de vida da Ordem de Servico (OS).
 */
public enum StatusOrdem {
    ABERTA,
    EM_ANDAMENTO,
    CONCLUIDA,
    CANCELADA
}
