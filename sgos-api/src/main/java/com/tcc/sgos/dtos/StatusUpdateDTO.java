package com.tcc.sgos.dtos;

/**
 * DTO para atualizacao semantica de status da Ordem de Servico (PUT).
 */
public class StatusUpdateDTO {

    private String status;

    public StatusUpdateDTO() {
    }

    public StatusUpdateDTO(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
