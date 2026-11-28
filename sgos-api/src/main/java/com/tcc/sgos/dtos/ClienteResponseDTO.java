package com.tcc.sgos.dtos;

import com.tcc.sgos.models.Cliente;
import java.time.LocalDateTime;

/**
 * DTO de resposta para dados de Cliente.
 */
public class ClienteResponseDTO {

    private Integer id;
    private String nome;
    private String telefone;
    private String endereco;
    private LocalDateTime criadoEm;

    public ClienteResponseDTO() {
    }

    public ClienteResponseDTO(Integer id, String nome, String telefone, String endereco, LocalDateTime criadoEm) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.criadoEm = criadoEm;
    }

    public static ClienteResponseDTO fromEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone(),
                cliente.getEndereco(),
                cliente.getCriadoEm()
        );
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }
}
