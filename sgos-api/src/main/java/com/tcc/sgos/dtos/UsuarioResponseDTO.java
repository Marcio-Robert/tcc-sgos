package com.tcc.sgos.dtos;

import com.tcc.sgos.models.PerfilUsuario;
import com.tcc.sgos.models.Usuario;
import java.time.LocalDateTime;

/**
 * DTO de resposta para Usuario/Tecnico (omite propositalmente o campo senha).
 */
public class UsuarioResponseDTO {

    private Integer id;
    private String nome;
    private String email;
    private PerfilUsuario perfil;
    private LocalDateTime criadoEm;

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Integer id, String nome, String email, PerfilUsuario perfil, LocalDateTime criadoEm) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;
        this.criadoEm = criadoEm;
    }

    public static UsuarioResponseDTO fromEntity(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getPerfil(),
                usuario.getCriadoEm()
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public PerfilUsuario getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilUsuario perfil) {
        this.perfil = perfil;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }
}
