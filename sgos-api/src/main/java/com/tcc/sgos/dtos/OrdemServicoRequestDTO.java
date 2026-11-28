package com.tcc.sgos.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Objeto de Transferencia de Dados para criacao de uma nova Ordem de Servico.
 */
public class OrdemServicoRequestDTO {

    @NotBlank(message = "A descricao da ordem de servico e obrigatoria.")
    @Size(max = 2000, message = "A descricao deve ter no maximo 2000 caracteres.")
    private String descricao;

    @NotNull(message = "O identificador do cliente (clienteId) e obrigatorio.")
    @Positive(message = "O identificador do cliente (clienteId) deve ser positivo.")
    private Integer clienteId;

    @NotNull(message = "O identificador do tecnico (tecnicoId) e obrigatorio.")
    @Positive(message = "O identificador do tecnico (tecnicoId) deve ser positivo.")
    private Integer tecnicoId;

    public OrdemServicoRequestDTO() {
    }

    public OrdemServicoRequestDTO(String descricao, Integer clienteId, Integer tecnicoId) {
        this.descricao = descricao;
        this.clienteId = clienteId;
        this.tecnicoId = tecnicoId;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getTecnicoId() {
        return tecnicoId;
    }

    public void setTecnicoId(Integer tecnicoId) {
        this.tecnicoId = tecnicoId;
    }
}
