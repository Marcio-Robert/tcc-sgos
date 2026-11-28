package com.tcc.sgos.services;

import com.tcc.sgos.dtos.ClienteRequestDTO;
import com.tcc.sgos.dtos.ClienteResponseDTO;
import com.tcc.sgos.exceptions.ResourceNotFoundException;
import com.tcc.sgos.models.Cliente;
import com.tcc.sgos.repositories.ClienteRepository;
import com.tcc.sgos.repositories.OrdemServicoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servico de negocio responsavel pelo ciclo de vida dos Clientes demandantes.
 */
@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final OrdemServicoRepository ordemServicoRepository;

    public ClienteService(ClienteRepository clienteRepository, OrdemServicoRepository ordemServicoRepository) {
        this.clienteRepository = clienteRepository;
        this.ordemServicoRepository = ordemServicoRepository;
    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(ClienteResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClienteResponseDTO buscarPorId(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com o ID: " + id));
        return ClienteResponseDTO.fromEntity(cliente);
    }

    @Transactional
    public ClienteResponseDTO criar(ClienteRequestDTO dto) {
        Cliente novo = new Cliente();
        novo.setNome(dto.getNome().trim());
        novo.setTelefone(dto.getTelefone() != null ? dto.getTelefone().trim() : null);
        novo.setEndereco(dto.getEndereco() != null ? dto.getEndereco().trim() : null);

        Cliente salvo = clienteRepository.save(novo);
        return ClienteResponseDTO.fromEntity(salvo);
    }

    @Transactional
    public void excluir(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente nao encontrado com o ID: " + id));

        if (ordemServicoRepository.existsByClienteId(id)) {
            throw new DataIntegrityViolationException(
                    "Nao e possivel excluir o cliente pois existem ordens de servico vinculadas."
            );
        }

        clienteRepository.delete(cliente);
        clienteRepository.flush();
    }
}
