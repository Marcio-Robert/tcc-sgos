package com.tcc.sgos;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tcc.sgos.dtos.ClienteRequestDTO;
import com.tcc.sgos.dtos.OrdemServicoRequestDTO;
import com.tcc.sgos.dtos.StatusUpdateDTO;
import com.tcc.sgos.dtos.UsuarioRequestDTO;
import com.tcc.sgos.models.OrdemServico;
import com.tcc.sgos.models.PerfilUsuario;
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
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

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
    // TESTES DE INFRAESTRUTURA & JPA (CT-05 A CT-07)
    // =========================================================================

    @Test
    @DisplayName("CT-05 / CT-06: Deve carregar o contexto da aplicacao e conectar via HikariCP")
    void contextLoads() {
        assertThat(usuarioRepository).isNotNull();
        assertThat(clienteRepository).isNotNull();
        assertThat(ordemServicoRepository).isNotNull();
    }

    @Test
    @DisplayName("CT-07: Deve carregar cliente e tecnico via @EntityGraph mesmo com FetchType.LAZY")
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
    // TESTES RESTFUL & SEGURANCA DE ORDENS DE SERVICO (CT-08 A CT-12)
    // =========================================================================

    @Test
    @DisplayName("CT-08: GET /api/ordens e filtro ?status=ABERTA devem retornar 200 OK sem expor senha")
    void deveListarOrdensSemExporSenhaEComFiltroPorStatus() throws Exception {
        mockMvc.perform(get("/api/ordens").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].descricao").isNotEmpty())
                .andExpect(jsonPath("$[0].status").isNotEmpty())
                .andExpect(jsonPath("$[0].cliente.nome").isNotEmpty())
                .andExpect(jsonPath("$[0].tecnico.nome").isNotEmpty())
                .andExpect(jsonPath("$[*].tecnico.senha").doesNotExist());

        mockMvc.perform(get("/api/ordens").param("status", "ABERTA").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[*].status", everyItem(equalTo("ABERTA"))));
    }

    @Test
    @Transactional
    @DisplayName("CT-09: POST /api/ordens deve criar OS em ABERTA sem senha e validar @Valid / JSON")
    void deveCriarNovaOrdemComSucessoEValidarErrosDeEntrada() throws Exception {
        OrdemServicoRequestDTO requestDTO = new OrdemServicoRequestDTO(
                "Teste automatizado de abertura de chamado via REST API MockMvc",
                1,
                2
        );

        mockMvc.perform(post("/api/ordens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.descricao").value("Teste automatizado de abertura de chamado via REST API MockMvc"))
                .andExpect(jsonPath("$.status").value("ABERTA"))
                .andExpect(jsonPath("$.cliente.id").value(1))
                .andExpect(jsonPath("$.tecnico.id").value(2))
                .andExpect(jsonPath("$.tecnico.senha").doesNotExist());

        // Bean Validation (@Valid): descricao vazia e IDs invalidos -> 400 Bad Request
        OrdemServicoRequestDTO invalido = new OrdemServicoRequestDTO("", -1, null);
        mockMvc.perform(post("/api/ordens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Dados de Entrada Invalidos"));

        // JSON malformado -> 400 Bad Request (sem cair em 500)
        mockMvc.perform(post("/api/ordens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"descricao\": \"quebrado\" "))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Payload JSON Invalido"));
    }

    @Test
    @Transactional
    @DisplayName("CT-10: PUT /api/ordens/{id}/status deve executar fluxo ABERTA -> EM_ANDAMENTO -> CONCLUIDA e CANCELADA")
    void deveAtualizarStatusValidamenteComRollback() throws Exception {
        // Fluxo completo: OS 1 (ABERTA -> EM_ANDAMENTO -> CONCLUIDA)
        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("EM_ANDAMENTO"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("EM_ANDAMENTO"));

        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("CONCLUIDA"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("CONCLUIDA"));

        // Cria nova OS e cancela diretamente a partir de ABERTA
        MvcResult criadoRes = mockMvc.perform(post("/api/ordens")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new OrdemServicoRequestDTO("OS para teste de cancelamento", 1, 2))))
                .andExpect(status().isCreated())
                .andReturn();
        int novaOsId = objectMapper.readTree(criadoRes.getResponse().getContentAsString()).get("id").asInt();

        mockMvc.perform(put("/api/ordens/{id}/status", novaOsId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("CANCELADA"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELADA"));
    }

    @Test
    @Transactional
    @DisplayName("CT-11: PUT /api/ordens/{id}/status deve bloquear transicoes invalidas e estados finais em RFC 8259")
    void deveBloquearTransicoesInvalidasEStatusInexistente() throws Exception {
        // Status inexistente
        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("STATUS_INEXISTENTE"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erro").value("Regra de Negocio Violada"))
                .andExpect(jsonPath("$.mensagem", containsString("Status informado invalido")));

        // Salto invalido: ABERTA (#1) -> CONCLUIDA
        mockMvc.perform(put("/api/ordens/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("CONCLUIDA"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem", containsString("Transicao de status invalida")));

        // Regressao invalida: EM_ANDAMENTO (#2) -> ABERTA
        mockMvc.perform(put("/api/ordens/2/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("ABERTA"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.mensagem", containsString("Transicao de status invalida")));

        // Estado terminal imutavel: CONCLUIDA (#4)
        mockMvc.perform(put("/api/ordens/4/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("EM_ANDAMENTO"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", containsString("CONCLUIDA")));

        // Estado terminal imutavel: CANCELADA (#5)
        mockMvc.perform(put("/api/ordens/5/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusUpdateDTO("ABERTA"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensagem", containsString("CANCELADA")));
    }

    @Test
    @DisplayName("CT-12: Deve responder com cabecalho CORS configurado para a origem do frontend PHP")
    void deveConterCabecalhoCORS() throws Exception {
        mockMvc.perform(options("/api/ordens")
                        .header("Origin", "http://localhost:8000")
                        .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:8000"));
    }

    // =========================================================================
    // TESTES DE USUARIOS, CLIENTES (ON DELETE RESTRICT) & 404 PADRONIZADO
    // =========================================================================

    @Test
    @Transactional
    @DisplayName("Seguranca Usuarios: GET/POST /api/usuarios sem campo senha e bloqueio de e-mail duplicado (409)")
    void deveGerenciarUsuariosSemExporSenhaEValidarEmailUnico() throws Exception {
        mockMvc.perform(get("/api/usuarios").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[*].senha").doesNotExist());

        UsuarioRequestDTO novo = new UsuarioRequestDTO(
                "Tecnico Novo",
                "novo.tecnico@sgos.com.br",
                "segredo123",
                PerfilUsuario.TECNICO
        );

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.email").value("novo.tecnico@sgos.com.br"))
                .andExpect(jsonPath("$.senha").doesNotExist());

        // E-mail duplicado (ja existente na carga inicial) -> 409 Conflict
        UsuarioRequestDTO duplicado = new UsuarioRequestDTO(
                "Duplicado",
                "carlos.gestor@sgos.com.br",
                "123456",
                PerfilUsuario.GESTOR
        );

        mockMvc.perform(post("/api/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicado)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.erro").value("Conflito de Integridade"));
    }

    @Test
    @Transactional
    @DisplayName("Clientes & ON DELETE RESTRICT: criar/excluir cliente livre (204) e bloquear exclusao com OS (409)")
    void deveGerenciarClientesERespeitarIntegridadeReferencial() throws Exception {
        ClienteRequestDTO novoCliente = new ClienteRequestDTO(
                "Clinica Horizonte Teste",
                "(86) 99999-0000",
                "Av. Frei Serafim, 100 - Teresina/PI"
        );

        MvcResult res = mockMvc.perform(post("/api/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(novoCliente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Clinica Horizonte Teste"))
                .andReturn();

        JsonNode created = objectMapper.readTree(res.getResponse().getContentAsString());
        int novoId = created.get("id").asInt();

        // Cliente sem OS vinculada pode ser excluido (204 No Content)
        mockMvc.perform(delete("/api/clientes/{id}", novoId))
                .andExpect(status().isNoContent());

        // Cliente 1 possui OS vinculada -> 409 Conflict (ON DELETE RESTRICT)
        mockMvc.perform(delete("/api/clientes/1"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409))
                .andExpect(jsonPath("$.erro").value("Conflito de Integridade"));
    }

    @Test
    @DisplayName("Recursos Inexistentes: GET /api/ordens/9999 e /api/clientes/9999 devem retornar 404 JSON")
    void deveRetornar404JsonParaRecursosInexistentes() throws Exception {
        mockMvc.perform(get("/api/ordens/9999").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.erro").value("Recurso Nao Encontrado"));

        mockMvc.perform(get("/api/clientes/9999").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.erro").value("Recurso Nao Encontrado"));
    }
}
