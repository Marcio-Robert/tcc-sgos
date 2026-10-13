package com.tcc.sgos.services;

import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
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
    public List<OrdemServico> listarTodas() {
        return ordemServicoRepository.findAllByOrderByDataAberturaDesc();
    }

    /**
     * Busca uma ordem de servico especifica pelo seu ID primario.
     */
    @Transactional(readOnly = true)
    public OrdemServico buscarPorId(Integer id) {
        return ordemServicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ordem de servico nao encontrada com o ID: " + id));
    }

    /**
     * Valida os dados de entrada e cria uma nova Ordem de Servico.
     */
    @Transactional
    public OrdemServico criar(OrdemServicoRequestDTO dto) {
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

        return ordemServicoRepository.save(novaOrdem);
    }

    /**
     * Atualiza o estado da ordem de servico no ciclo de atendimento.
     */
    @Transactional
    public OrdemServico atualizarStatus(Integer id, String statusStr) {
        if (statusStr == null || statusStr.trim().isEmpty()) {
            throw new BusinessException("O campo status e obrigatorio para atualizacao.");
        }

        StatusOrdem novoStatus;
        try {
            novoStatus = StatusOrdem.valueOf(statusStr.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessException("Status informado invalido: '" + statusStr + "'. Valores aceitos: ABERTA, EM_ANDAMENTO, CONCLUIDA, CANCELADA.");
        }

        OrdemServico os = buscarPorId(id);

        // Regra de integridade: bloqueia alteracao de ordens ja finalizadas
        if (os.getStatus() == StatusOrdem.CONCLUIDA && novoStatus != StatusOrdem.CONCLUIDA) {
            throw new BusinessException("Nao e permitido alterar o status de uma ordem de servico ja CONCLUIDA.");
        }
        if (os.getStatus() == StatusOrdem.CANCELADA && novoStatus != StatusOrdem.CANCELADA) {
            throw new BusinessException("Nao e permitido reabrir uma ordem de servico CANCELADA.");
        }

        os.setStatus(novoStatus);
        return ordemServicoRepository.save(os);
    }
}
