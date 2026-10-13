package com.tcc.sgos;

import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import com.tcc.sgos.repositories.ClienteRepository;
import com.tcc.sgos.repositories.OrdemServicoRepository;
import com.tcc.sgos.repositories.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SgosApiApplicationTests {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private OrdemServicoRepository ordemServicoRepository;

    @Test
    @DisplayName("CT-05 / CT-06: Deve carregar o contexto da aplicacao e conectar via HikariCP")
    void contextLoads() {
        assertThat(usuarioRepository).isNotNull();
        assertThat(clienteRepository).isNotNull();
        assertThat(ordemServicoRepository).isNotNull();
    }

    @Test
    @DisplayName("CT-07: Deve validar o mapeamento JPA das entidades e recuperar registros de teste")
    void deveMapearEntidadesEConsultarDadosDoBanco() {
        // Valida contagem de registros do banco da Sprint 1
        assertThat(usuarioRepository.count()).isGreaterThanOrEqualTo(3);
        assertThat(clienteRepository.count()).isGreaterThanOrEqualTo(3);
        assertThat(ordemServicoRepository.count()).isGreaterThanOrEqualTo(5);

        // Valida busca por status e navegabilidade do relacionamento JPA (ManyToOne)
        List<OrdemServico> ordensAbertas = ordemServicoRepository.findByStatus(StatusOrdem.ABERTA);
        assertThat(ordensAbertas).isNotEmpty();

        OrdemServico os = ordensAbertas.get(0);
        assertThat(os.getCliente()).isNotNull();
        assertThat(os.getCliente().getNome()).isNotBlank();
        assertThat(os.getTecnico()).isNotNull();
        assertThat(os.getTecnico().getNome()).isNotBlank();
    }
}
