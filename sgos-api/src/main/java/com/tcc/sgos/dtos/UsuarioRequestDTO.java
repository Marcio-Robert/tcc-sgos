package com.tcc.sgos.dtos;

import com.tcc.sgos.models.PerfilUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO para cadastro de um novo Usuario/Tecnico operador.
 */
public class UsuarioRequestDTO {

    @NotBlank(message = "O nome do usuario e obrigatorio.")
    @Size(max = 100, message = "O nome deve ter no maximo 100 caracteres.")
    private String nome;

    @NotBlank(message = "O e-mail e obrigatorio.")
    @Email(message = "Informe um endereco de e-mail valido.")
    @Size(max = 120, message = "O e-mail deve ter no maximo 120 caracteres.")
    private String email;

    @NotBlank(message = "A senha e obrigatoria.")
    @Size(min = 6, max = 100, message = "A senha deve ter entre 6 e 100 caracteres.")
    private String senha;

    @NotNull(message = "O perfil do usuario e obrigatorio.")
    private PerfilUsuario perfil;

    public UsuarioRequestDTO() {
    }

    public UsuarioRequestDTO(String nome, String email, String senha, PerfilUsuario perfil) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }
}
