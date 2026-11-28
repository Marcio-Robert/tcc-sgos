package com.tcc.sgos.dtos;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para atualizacao semantica de status da Ordem de Servico (PUT).
 */
public class StatusUpdateDTO {

    @NotBlank(message = "O campo status e obrigatorio para atualizacao.")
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
