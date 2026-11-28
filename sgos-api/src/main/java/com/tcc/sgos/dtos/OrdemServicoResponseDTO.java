package com.tcc.sgos.dtos;

import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import java.time.LocalDateTime;

/**
 * DTO de resposta para Ordem de Servico (preserva integridade do dominio sem expor credenciais).
 */
public class OrdemServicoResponseDTO {

    private Integer id;
    private String descricao;
    private LocalDateTime dataAbertura;
    private StatusOrdem status;
    private ClienteResponseDTO cliente;
    private UsuarioResponseDTO tecnico;

    public OrdemServicoResponseDTO() {
    }

    public OrdemServicoResponseDTO(
            Integer id,
            String descricao,
            LocalDateTime dataAbertura,
            StatusOrdem status,
            ClienteResponseDTO cliente,
            UsuarioResponseDTO tecnico) {
        this.id = id;
        this.descricao = descricao;
        this.dataAbertura = dataAbertura;
        this.status = status;
        this.cliente = cliente;
        this.tecnico = tecnico;
    }

    public static OrdemServicoResponseDTO fromEntity(OrdemServico os) {
        if (os == null) {
            return null;
        }
        return new OrdemServicoResponseDTO(
                os.getId(),
                os.getDescricao(),
                os.getDataAbertura(),
                os.getStatus(),
                ClienteResponseDTO.fromEntity(os.getCliente()),
                UsuarioResponseDTO.fromEntity(os.getTecnico())
        );
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDateTime dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public StatusOrdem getStatus() {
        return status;
    }

    public void setStatus(StatusOrdem status) {
        this.status = status;
    }

    public ClienteResponseDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteResponseDTO cliente) {
        this.cliente = cliente;
    }

    public UsuarioResponseDTO getTecnico() {
        return tecnico;
    }

    public void setTecnico(UsuarioResponseDTO tecnico) {
        this.tecnico = tecnico;
    }
}
