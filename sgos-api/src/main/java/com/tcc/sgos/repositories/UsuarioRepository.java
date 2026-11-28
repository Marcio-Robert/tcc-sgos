package com.tcc.sgos.repositories;

import com.tcc.sgos.models.PerfilUsuario;
import com.tcc.sgos.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<Usuario> findByPerfil(PerfilUsuario perfil);
}
