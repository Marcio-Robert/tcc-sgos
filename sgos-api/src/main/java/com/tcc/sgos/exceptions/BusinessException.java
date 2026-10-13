package com.tcc.sgos.exceptions;

/**
 * Excecao lancada para violacoes de regras de negocio (ex: transicao invalida de status, dados obrigatorios nulos).
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
