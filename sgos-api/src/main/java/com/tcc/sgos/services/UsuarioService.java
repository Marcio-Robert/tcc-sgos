package com.tcc.sgos.services;

import com.tcc.sgos.dtos.UsuarioRequestDTO;
import com.tcc.sgos.dtos.UsuarioResponseDTO;
import com.tcc.sgos.exceptions.ResourceNotFoundException;
import com.tcc.sgos.models.Usuario;
import com.tcc.sgos.repositories.UsuarioRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servico de negocio responsavel pelos Usuarios (Gestores e Tecnicos) sem expor credenciais.
 */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario nao encontrado com o ID: " + id));
        return UsuarioResponseDTO.fromEntity(usuario);
    }

    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {
        String emailNormalizado = dto.getEmail().trim().toLowerCase();
        if (usuarioRepository.existsByEmailIgnoreCase(emailNormalizado)) {
            throw new DataIntegrityViolationException("Ja existe um usuario cadastrado com o e-mail informado.");
        }

        Usuario novo = new Usuario();
        novo.setNome(dto.getNome().trim());
        novo.setEmail(emailNormalizado);
        novo.setSenha(dto.getSenha());
        novo.setPerfil(dto.getPerfil());

        Usuario salvo = usuarioRepository.save(novo);
        return UsuarioResponseDTO.fromEntity(salvo);
    }
}
