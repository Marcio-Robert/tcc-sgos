package com.tcc.sgos.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para cadastro de um novo Cliente demandante.
 */
public class ClienteRequestDTO {

    @NotBlank(message = "O nome do cliente e obrigatorio.")
    @Size(max = 120, message = "O nome do cliente deve ter no maximo 120 caracteres.")
    private String nome;

    @Size(max = 20, message = "O telefone deve ter no maximo 20 caracteres.")
    private String telefone;

    @Size(max = 255, message = "O endereco deve ter no maximo 255 caracteres.")
    private String endereco;

    public ClienteRequestDTO() {
    }

    public ClienteRequestDTO(String nome, String telefone, String endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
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
}
