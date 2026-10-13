package com.tcc.sgos.exceptions;

/**
 * Excecao lancada quando um recurso solicitado (OS, Cliente ou Tecnico) nao e encontrado.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
