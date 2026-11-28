package com.tcc.sgos.models;

import com.tcc.sgos.exceptions.BusinessException;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidade central que controla o ciclo de vida das Ordens de Servico.
 */
@Entity
@Table(name = "ordens_servico")
public class OrdemServico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Column(name = "data_abertura", nullable = false)
    private LocalDateTime dataAbertura;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusOrdem status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_id", nullable = false)
    private Usuario tecnico;

    public OrdemServico() {
    }

    public OrdemServico(Integer id, String descricao, LocalDateTime dataAbertura, StatusOrdem status, Cliente cliente, Usuario tecnico) {
        this.id = id;
        this.descricao = descricao;
        this.dataAbertura = dataAbertura;
        this.status = status;
        this.cliente = cliente;
        this.tecnico = tecnico;
    }

    @PrePersist
    protected void onCreate() {
        if (this.dataAbertura == null) {
            this.dataAbertura = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusOrdem.ABERTA;
        }
    }

    /**
     * Valida se a transicao solicitada respeita a maquina de estados finitos da OS:
     * ABERTA -> EM_ANDAMENTO | CANCELADA
     * EM_ANDAMENTO -> CONCLUIDA | CANCELADA
     * Estados terminais (CONCLUIDA e CANCELADA) sao imutaveis.
     */
    public boolean validarTransicaoEstado(StatusOrdem novoStatus) {
        if (novoStatus == null || this.status == null || this.status == novoStatus) {
            return false;
        }
        return switch (this.status) {
            case ABERTA -> novoStatus == StatusOrdem.EM_ANDAMENTO || novoStatus == StatusOrdem.CANCELADA;
            case EM_ANDAMENTO -> novoStatus == StatusOrdem.CONCLUIDA || novoStatus == StatusOrdem.CANCELADA;
            case CONCLUIDA, CANCELADA -> false;
        };
    }

    /**
     * Aplica a transicao de status no dominio apos validar a maquina de estados.
     */
    public void atualizarStatus(StatusOrdem novoStatus) {
        if (novoStatus == null) {
            throw new BusinessException("O novo status da ordem de servico e obrigatorio.");
        }
        if (this.status == StatusOrdem.CONCLUIDA) {
            throw new BusinessException("Nao e permitido alterar o status de uma ordem de servico ja CONCLUIDA.");
        }
        if (this.status == StatusOrdem.CANCELADA) {
            throw new BusinessException("Nao e permitido reabrir ou alterar uma ordem de servico CANCELADA.");
        }
        if (!validarTransicaoEstado(novoStatus)) {
            throw new BusinessException(
                    "Transicao de status invalida de '" + this.status + "' para '" + novoStatus + "'."
            );
        }
        this.status = novoStatus;
    }

    // Getters e Setters explicitos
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

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Usuario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Usuario tecnico) {
        this.tecnico = tecnico;
    }
}
