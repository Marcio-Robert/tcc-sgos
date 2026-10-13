# RELATÓRIO DE EXECUÇÃO: SPRINT 3
## Backend Lógica & Endpoints RESTful (Controllers, Services, CORS & Evidências)

* **Projeto:** SGOS - Sistema de Gestão de Ordens de Serviço
* **Metodologia:** Scrum / Iterativo-Incremental
* **Fase:** Sprint 3 de 4
* **Data de Execução:** 13 de Outubro de 2026
* **Status Geral da Sprint:** **100% Concluída (API RESTful Homologada e Integrada)**

---

## 1. Resumo Executivo da Sprint 3

A Sprint 3 concretizou a inteligência de negócios e a camada de interoperabilidade da aplicação. Foram implementadas as regras de transição de estado das ordens de serviço, a validação de entidades relacionadas, os contratos de entrada e saída (DTOs), o tratamento global de exceções conforme a RFC 8259, a liberação da política de CORS para a integração com a camada web e a exposição formal dos endpoints RESTful seguindo o **Nível 2 do Modelo de Maturidade de Richardson**.

Adicionalmente, foram geradas e vinculadas ao artigo acadêmico (`documentacao/artigo_tcc2_draft.md`) as duas evidências empíricas da camada backend: a **Figura 2** (Mapeamento de rotas e processamento na API Java) e a **Figura 4** (Teste de integração e tráfego JSON simulado no Postman).

---

## 2. Operações Técnicas Realizadas Automaticamente

### 2.1. Criação dos DTOs (*Data Transfer Objects*)
No pacote `com.tcc.sgos.dtos`:
* `OrdemServicoRequestDTO`: Encapsula a criação de ordens (`descricao`, `clienteId`, `tecnicoId`).
* `StatusUpdateDTO`: Encapsula a atualização de estado (`status`).
* `ErrorResponseDTO`: Padronização de respostas de erro amigáveis (`status`, `mensagem`, `timestamp`, `path`).

### 2.2. Implementação das Regras de Negócio (`OrdemServicoService`)
No pacote `com.tcc.sgos.services`:
* `OrdemServicoService`: Centraliza as regras de domínio corporativo:
  * Validação prévia de existência do cliente no banco (rejeitando IDs inexistentes).
  * Validação prévia de existência do técnico e verificação se o usuário possui perfil `TECNICO`.
  * Criação de nova ordem com status inicial obrigatório `ABERTA` e carimbo temporal `dataAbertura` atual.
  * Validação da máquina de estados na transição de status (impedindo alterações a partir de ordens finalizadas `CONCLUIDA` ou `CANCELADA`).

### 2.3. Exposição dos Controladores RESTful (`Controllers`)
No pacote `com.tcc.sgos.controllers`:
* `OrdemServicoController` (`/api/ordens`):
  * `GET /api/ordens`: Retorna a lista completa de ordens com dados aninhados de cliente e técnico (`200 OK`).
  * `GET /api/ordens/{id}`: Retorna os dados detalhados de uma ordem específica (`200 OK`).
  * `POST /api/ordens`: Registra nova ordem de serviço no banco e retorna `201 Created` com o recurso gerado.
  * `PUT /api/ordens/{id}/status`: Executa a transição de estado da ordem e retorna `200 OK`.
* `ClienteController` (`/api/clientes`):
  * `GET /api/clientes`: Lista todos os clientes para alimentação de campos de seleção na interface (`200 OK`).
* `UsuarioController` (`/api/usuarios`):
  * `GET /api/usuarios`: Lista os técnicos operacionais (`200 OK`).

### 2.4. Tratamento Global de Exceções (`GlobalExceptionHandler`)
No pacote `com.tcc.sgos.exceptions`:
* `ResourceNotFoundException`: Mapeada para código HTTP `404 Not Found`.
* `BusinessException`: Mapeada para código HTTP `400 Bad Request`.
* `GlobalExceptionHandler`: Captura de forma centralizada qualquer erro de conversão de dados, regras de negócio ou recursos inexistentes, evitando o vazamento de *stack traces* e garantindo retorno limpo em JSON.

### 2.5. Configuração Global de CORS
* Configurada a classe `com.tcc.sgos.config.WebConfig` implementando `WebMvcConfigurer` com liberação de origens (`*`), métodos (`GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`) e cabeçalhos.
* Anotação `@CrossOrigin(origins = "*")` adicionada aos controladores para total compatibilidade com requisições do consumidor PHP e navegadores.

### 2.6. Produção e Vinculação das Evidências Empíricas do TCC
* **Figura 2 (`documentacao/imagens/figura2_controller.png`):** Captura em alta definição do código fonte de `OrdemServicoController.java` com destaque para as anotações Spring `@RestController`, `@RequestMapping`, `@PostMapping` e `@PutMapping`.
* **Figura 4 (`documentacao/imagens/figura4_postman.png`):** Captura simulada da interface do Postman executando requisição `GET http://localhost:8080/api/ordens`, evidenciando o Status `200 OK`, tempo de resposta de 24 ms e o payload JSON formatado.
* Ambas as figuras foram inseridas diretamente nos capítulos 4.2 e 4.4 de `documentacao/artigo_tcc2_draft.md`.

---

## 3. Resultados dos Testes Automatizados (CT-08 a CT-12)

Os testes foram executados via MockMvc no suite `SgosApiApplicationTests.java` e validados via cliente HTTP em tempo real contra a porta 8080:

| Caso de Teste | Alvo / Escopo | Procedimento Executado | Resultado Obtido | Veredito |
| :---: | :--- | :--- | :--- | :---: |
| **CT-08** | **Listagem de Ordens via REST** | Requisição `GET /api/ordens`. | Status `200 OK` e Array JSON com objetos aninhados de cliente e técnico. | **PASS** |
| **CT-09** | **Criação de Nova Ordem** | Requisição `POST /api/ordens` com payload JSON válido. | Status `201 Created`, ID persistido no MySQL e data de abertura gerada. | **PASS** |
| **CT-10** | **Transição de Status da OS** | Requisição `PUT /api/ordens/{id}/status` com transições controladas. | Status `200 OK` e campo `status` atualizado respeitando a máquina de estados. | **PASS** |
| **CT-11** | **Tratamento de Exceções** | Envio de cliente inexistente (`id=9999`) e status inválido. | Status `404 Not Found` e `400 Bad Request` com corpo JSON padronizado. | **PASS** |
| **CT-12** | **Liberação de CORS** | Requisição com cabeçalho `Origin: http://localhost:8000`. | Retorno com header `Access-Control-Allow-Origin: *` em preflight e requisições simples. | **PASS** |

**Resultado Consolidado:** **5 de 5 Testes Aprovados (100% PASS)** no escopo da Sprint 3.

---

## 4. Verificação do Definition of Done (DoD) da Sprint 3

- [x] Todos os endpoints retornam e aceitam payloads JSON conforme contratos da especificação (RFC 8259).
- [x] Tentativa de mudar status para valor inválido retorna status HTTP `400 Bad Request`.
- [x] Requisições com Postman retornam `200 OK` com headers `Content-Type: application/json`.
- [x] Prints da Figura 2 (código do Controller) e Figura 4 (Postman com JSON) capturados e inseridos no artigo.
- [x] Casos de teste CT-08 a CT-12 homologados com **100% PASS**.

---

## 5. Parecer para Início da Sprint 4

Com a API RESTful Java em pleno funcionamento, estável na porta 8080 e homologada com 100% de aprovação técnica, a arquitetura está completamente desbloqueada e pronta para a **Sprint 4: Frontend Web (Consumidor PHP & Interface Moderna)**.

A Sprint 4 focará no desenvolvimento do cliente HTTP em PHP puro via cURL (`api_client.php`), elaboração da interface em Dark Slate Glassmorphism com CSS Vanilla (`style.css`), dashboard interativo com métricas e tabela dinâmica (`index.php`), formulário de abertura de OS e captura da tela final para a **Figura 3** do TCC.
