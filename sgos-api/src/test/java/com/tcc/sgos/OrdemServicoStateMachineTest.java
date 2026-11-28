package com.tcc.sgos;

import com.tcc.sgos.exceptions.BusinessException;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Testes unitarios puros da maquina de estados finitos da entidade OrdemServico.
 */
class OrdemServicoStateMachineTest {

    private OrdemServico novaOrdemComStatus(StatusOrdem status) {
        OrdemServico os = new OrdemServico();
        os.setId(1);
        os.setDescricao("Ordem de teste unitario");
        os.setStatus(status);
        return os;
    }

    @Test
    @DisplayName("Deve permitir transicoes validas a partir de ABERTA (EM_ANDAMENTO ou CANCELADA)")
    void devePermitirTransicoesValidasDeAberta() {
        OrdemServico os1 = novaOrdemComStatus(StatusOrdem.ABERTA);
        assertThat(os1.validarTransicaoEstado(StatusOrdem.EM_ANDAMENTO)).isTrue();
        os1.atualizarStatus(StatusOrdem.EM_ANDAMENTO);
        assertThat(os1.getStatus()).isEqualTo(StatusOrdem.EM_ANDAMENTO);

        OrdemServico os2 = novaOrdemComStatus(StatusOrdem.ABERTA);
        assertThat(os2.validarTransicaoEstado(StatusOrdem.CANCELADA)).isTrue();
        os2.atualizarStatus(StatusOrdem.CANCELADA);
        assertThat(os2.getStatus()).isEqualTo(StatusOrdem.CANCELADA);
    }

    @Test
    @DisplayName("Deve permitir transicoes validas a partir de EM_ANDAMENTO (CONCLUIDA ou CANCELADA)")
    void devePermitirTransicoesValidasDeEmAndamento() {
        OrdemServico os1 = novaOrdemComStatus(StatusOrdem.EM_ANDAMENTO);
        assertThat(os1.validarTransicaoEstado(StatusOrdem.CONCLUIDA)).isTrue();
        os1.atualizarStatus(StatusOrdem.CONCLUIDA);
        assertThat(os1.getStatus()).isEqualTo(StatusOrdem.CONCLUIDA);

        OrdemServico os2 = novaOrdemComStatus(StatusOrdem.EM_ANDAMENTO);
        assertThat(os2.validarTransicaoEstado(StatusOrdem.CANCELADA)).isTrue();
        os2.atualizarStatus(StatusOrdem.CANCELADA);
        assertThat(os2.getStatus()).isEqualTo(StatusOrdem.CANCELADA);
    }

    @Test
    @DisplayName("Deve bloquear salto ABERTA -> CONCLUIDA e regressao EM_ANDAMENTO -> ABERTA")
    void deveBloquearSaltosERegressoes() {
        OrdemServico osAberta = novaOrdemComStatus(StatusOrdem.ABERTA);
        assertThat(osAberta.validarTransicaoEstado(StatusOrdem.CONCLUIDA)).isFalse();
        assertThatThrownBy(() -> osAberta.atualizarStatus(StatusOrdem.CONCLUIDA))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Transicao de status invalida");

        OrdemServico osAndamento = novaOrdemComStatus(StatusOrdem.EM_ANDAMENTO);
        assertThat(osAndamento.validarTransicaoEstado(StatusOrdem.ABERTA)).isFalse();
        assertThatThrownBy(() -> osAndamento.atualizarStatus(StatusOrdem.ABERTA))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Transicao de status invalida");
    }

    @Test
    @DisplayName("Deve tornar estados finais CONCLUIDA e CANCELADA imutaveis e rejeitar nulos/repeticoes")
    void deveBloquearEstadosTerminaisNulosERepeticoes() {
        for (StatusOrdem destino : StatusOrdem.values()) {
            OrdemServico concluida = novaOrdemComStatus(StatusOrdem.CONCLUIDA);
            assertThat(concluida.validarTransicaoEstado(destino)).isFalse();
            assertThatThrownBy(() -> concluida.atualizarStatus(destino))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining("CONCLUIDA");

            OrdemServico cancelada = novaOrdemComStatus(StatusOrdem.CANCELADA);
            assertThat(cancelada.validarTransicaoEstado(destino)).isFalse();
            assertThatThrownBy(() -> cancelada.atualizarStatus(destino))
                    .isInstanceOf(BusinessException.class)
                    .hasMessageContaining("CANCELADA");
        }

        OrdemServico aberta = novaOrdemComStatus(StatusOrdem.ABERTA);
        assertThat(aberta.validarTransicaoEstado(null)).isFalse();
        assertThat(aberta.validarTransicaoEstado(StatusOrdem.ABERTA)).isFalse();
        assertThatThrownBy(() -> aberta.atualizarStatus(null)).isInstanceOf(BusinessException.class);
        assertThatThrownBy(() -> aberta.atualizarStatus(StatusOrdem.ABERTA)).isInstanceOf(BusinessException.class);
    }
}
