package com.tcc.sgos.services;

import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
import com.tcc.sgos.dtos.OrdemServicoResponseDTO;
import com.tcc.sgos.exceptions.BusinessException;
import com.tcc.sgos.exceptions.ResourceNotFoundException;
import com.tcc.sgos.models.Cliente;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.PerfilUsuario;
import com.tcc.sgos.models.StatusOrdem;
import com.tcc.sgos.models.Usuario;
import com.tcc.sgos.repositories.ClienteRepository;
import com.tcc.sgos.repositories.OrdemServicoRepository;
import com.tcc.sgos.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrdemServicoService {

    private final OrdemServicoRepository ordemServicoRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;

    public OrdemServicoService(OrdemServicoRepository ordemServicoRepository,
                               ClienteRepository clienteRepository,
                               UsuarioRepository usuarioRepository) {
        this.ordemServicoRepository = ordemServicoRepository;
        this.clienteRepository = clienteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Recupera todas as ordens de servico cadastradas no sistema.
     */
    @Transactional(readOnly = true)
    public List<OrdemServicoResponseDTO> listarTodas() {
        return listarTodas(null);
    }

    /**
     * Recupera as ordens de servico com filtro opcional por status.
     */
    @Transactional(readOnly = true)
    public List<OrdemServicoResponseDTO> listarTodas(String statusFiltro) {
        List<OrdemServico> ordens;
        if (statusFiltro != null && !statusFiltro.trim().isEmpty()) {
            StatusOrdem status = parseStatus(statusFiltro);
            ordens = ordemServicoRepository.findByStatusOrderByDataAberturaDesc(status);
        } else {
            ordens = ordemServicoRepository.findAllByOrderByDataAberturaDesc();
        }
        return ordens.stream()
                .map(OrdemServicoResponseDTO::fromEntity)
                .toList();
    }

    /**
     * Busca uma ordem de servico especifica pelo seu ID primario.
     */
    @Transactional(readOnly = true)
    public OrdemServicoResponseDTO buscarPorId(Integer id) {
        OrdemServico os = ordemServicoRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de servico nao encontrada com o ID: " + id));
        return OrdemServicoResponseDTO.fromEntity(os);
    }

    /**
     * Valida os dados de entrada e cria uma nova Ordem de Servico.
     */
    @Transactional
    public OrdemServicoResponseDTO criar(OrdemServicoRequestDTO dto) {
        if (dto == null) {
            throw new BusinessException("Os dados da ordem de servico nao podem ser nulos.");
        }
        if (dto.getDescricao() == null || dto.getDescricao().trim().isEmpty()) {
            throw new BusinessException("A descricao da ordem de servico e obrigatoria.");
        }
        if (dto.getClienteId() == null) {
            throw new BusinessException("O identificador do cliente (clienteId) e obrigatorio.");
        }
        if (dto.getTecnicoId() == null) {
            throw new BusinessException("O identificador do tecnico (tecnicoId) e obrigatorio.");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com o ID: " + dto.getClienteId()));

        Usuario tecnico = usuarioRepository.findById(dto.getTecnicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Tecnico nao encontrado com o ID: " + dto.getTecnicoId()));

        if (tecnico.getPerfil() != PerfilUsuario.TECNICO && tecnico.getPerfil() != PerfilUsuario.GESTOR) {
            throw new BusinessException("O usuario selecionado nao possui perfil apto para atendimento.");
        }

        OrdemServico novaOrdem = new OrdemServico();
        novaOrdem.setDescricao(dto.getDescricao().trim());
        novaOrdem.setCliente(cliente);
        novaOrdem.setTecnico(tecnico);
        novaOrdem.setStatus(StatusOrdem.ABERTA);
        novaOrdem.setDataAbertura(LocalDateTime.now());

        OrdemServico salva = ordemServicoRepository.save(novaOrdem);
        return OrdemServicoResponseDTO.fromEntity(salva);
    }

    /**
     * Atualiza o estado da ordem de servico delegando a validacao da maquina de estados ao dominio.
     */
    @Transactional
    public OrdemServicoResponseDTO atualizarStatus(Integer id, String statusStr) {
        StatusOrdem novoStatus = parseStatus(statusStr);
        OrdemServico os = ordemServicoRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de servico nao encontrada com o ID: " + id));

        os.atualizarStatus(novoStatus);
        OrdemServico atualizada = ordemServicoRepository.save(os);
        return OrdemServicoResponseDTO.fromEntity(atualizada);
    }

    private StatusOrdem parseStatus(String statusStr) {
        if (statusStr == null || statusStr.trim().isEmpty()) {
            throw new BusinessException("O campo status e obrigatorio para atualizacao.");
        }
        try {
            return StatusOrdem.valueOf(statusStr.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessException(
                    "Status informado invalido: '" + statusStr + "'. Valores aceitos: ABERTA, EM_ANDAMENTO, CONCLUIDA, CANCELADA."
            );
        }
    }
}
