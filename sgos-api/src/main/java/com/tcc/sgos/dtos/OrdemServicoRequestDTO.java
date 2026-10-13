package com.tcc.sgos.dtos;

/**
 * Objeto de Transferencia de Dados para criacao de uma nova Ordem de Servico.
 */
public class OrdemServicoRequestDTO {

    private String descricao;
    private Integer clienteId;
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
