package com.tcc.sgos;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
import com.tcc.sgos.dtos.StatusUpdateDTO;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.StatusOrdem;
import com.tcc.sgos.repositories.ClienteRepository;
import com.tcc.sgos.repositories.OrdemServicoRepository;
import com.tcc.sgos.repositories.UsuarioRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SgosApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private OrdemServicoRepository ordemServicoRepository;

    // =========================================================================
    // TESTES DA SPRINT 2 (CORE, JPA & HIKARICP)
    // =========================================================================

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
        assertThat(usuarioRepository.count()).isGreaterThanOrEqualTo(3);
        assertThat(clienteRepository.count()).isGreaterThanOrEqualTo(3);
        assertThat(ordemServicoRepository.count()).isGreaterThanOrEqualTo(5);

        List<OrdemServico> ordensAbertas = ordemServicoRepository.findByStatus(StatusOrdem.ABERTA);
        assertThat(ordensAbertas).isNotEmpty();

        OrdemServico os = ordensAbertas.get(0);
        assertThat(os.getCliente()).isNotNull();
        assertThat(os.getCliente().getNome()).isNotBlank();
        assertThat(os.getTecnico()).isNotNull();
        assertThat(os.getTecnico().getNome()).isNotBlank();
    }

    // =========================================================================
    // TESTES DA SPRINT 3 (ENDPOINTS RESTful, REGRAS DE NEGOCIO E CORS)
    // =========================================================================

    @Test
    @DisplayName("CT-08: GET /api/ordens deve retornar 200 OK com Array JSON estruturado")
    void deveListarOrdensComSucesso() throws Exception {
        mockMvc.perform(get("/api/ordens")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(5))))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].descricao").isNotEmpty())
                .andExpect(jsonPath("$[0].status").isNotEmpty())
                .andExpect(jsonPath("$[0].cliente.nome").isNotEmpty())
                .andExpect(jsonPath("$[0].tecnico.nome").isNotEmpty());
    }

    @Test
    @DisplayName("CT-09: POST /api/ordens deve criar nova OS e retornar 201 Created")
    void deveCriarNovaOrdemComSucesso() throws Exception {
        OrdemServicoRequestDTO requestDTO = new OrdemServicoRequestDTO(
                "Teste automatizado de abertura de chamado via REST API MockMvc",
                1, // Tech Solutions
                2  // Lucas Técnico
        );

        mockMvc.perform(post("/api/ordens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.descricao").value("Teste automatizado de abertura de chamado via REST API MockMvc"))
                .andExpect(jsonPath("$.status").value("ABERTA"))
                .andExpect(jsonPath("$.cliente.id").value(1))
                .andExpect(jsonPath("$.tecnico.id").value(2));
    }

    @Test
    @DisplayName("CT-10: PUT /api/ordens/{id}/status deve atualizar status e retornar 200 OK")
    void deveAtualizarStatusComSucesso() throws Exception {
        StatusUpdateDTO updateDTO = new StatusUpdateDTO("EM_ANDAMENTO");

        // Atualiza a OS 1 (que inicia em ABERTA)
        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("EM_ANDAMENTO"));
    }

    @Test
    @DisplayName("CT-11: Deve tratar payload invalido com 400 Bad Request e JSON padronizado")
    void deveRetornar400ParaStatusInvalido() throws Exception {
        StatusUpdateDTO statusInvalido = new StatusUpdateDTO("STATUS_INEXISTENTE");

        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(statusInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Regra de Negocio Violada"))
                .andExpect(jsonPath("$.mensagem", containsString("Status informado invalido")));
    }

    @Test
    @DisplayName("CT-12: Deve responder com cabecalho CORS habilitado para clientes externos")
    void deveConterCabecalhoCORS() throws Exception {
        mockMvc.perform(options("/api/ordens")
                        .header("Origin", "http://localhost:8000")
                        .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk())
                .andExpect(header().exists("Access-Control-Allow-Origin"));
    }
}
