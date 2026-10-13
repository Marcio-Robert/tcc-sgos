# PRODUCT BACKLOG & SPRINT PLANNING (SGOS)

Este documento estabelece o backlog oficial do produto e o planejamento de Sprints para o desenvolvimento do **Sistema de Gestão de Ordens de Serviço (SGOS)**, adotando o modelo iterativo-incremental da metodologia ágil Scrum. O objetivo de cada ciclo é gerar incrementos de software funcionais e as evidências práticas exigidas para a conclusão do TCC 2.

---

## ESTRUTURA GERAL DAS SPRINTS

| Sprint | Foco Temático | Entregável Funcional | Evidência Acadêmica (TCC) | Status |
| :---: | :--- | :--- | :--- | :---: |
| **Sprint 1** | Engenharia de Dados & Persistência | Banco de dados MySQL modelado, script DDL/DML, massa de testes e suite CT-01 a CT-04. | **Figura 1:** Diagrama Entidade-Relacionamento (DER) | **CONCLUÍDA (100% PASS)** |
| **Sprint 2** | Backend Core & Mapeamento ORM | Projeto Spring Boot estruturado, conexão ativa, entidades JPA e testes CT-05 a CT-07. | Base de código backend | **CONCLUÍDA (100% PASS)** |
| **Sprint 3** | Lógica de Domínio & Endpoints REST | Endpoints de CRUD e transição de status com validações e testes Postman. | **Figuras 2 e 4:** Código da API e Teste Postman (200 OK) | **PRONTA P/ INÍCIO** |
| **Sprint 4** | Camada de Apresentação & UI/UX | Dashboard interativo e formulário em PHP consumindo a API Java via HTTP. | **Figura 3:** Interface gráfica consumidora (Dashboard) | *Pendente* |

---

## DETALHAMENTO DAS SPRINTS

### SPRINT 1: Fundação de Dados (Banco de Dados & Persistência Relacional) - [CONCLUÍDA]
**Meta da Sprint:** Criar o banco de dados relacional no MySQL com suporte a transações ACID (InnoDB), assegurar integridade referencial por chaves estrangeiras e fornecer uma massa de dados completa para os testes subsequentes.
**Validação de Qualidade:** Bateria de testes CT-01 a CT-04 aprovada com 100% PASS (conforme `documentacao/politica_testes.md`).

* [x] **Task 1.1:** Criar o script DDL idempotente em `database/schema.sql` contendo a criação do banco de dados `sgos_db` e das tabelas `usuarios`, `clientes` e `ordens_servico` com tipos de dados, chaves primárias e relacionamentos adequados.
* [x] **Task 1.2:** Implementar comandos DML de carga inicial (*Seed Data*) no mesmo arquivo ou script complementar, inserindo usuários (Gestor e Técnico), clientes e ordens de serviço distribuídas nos 4 status (`ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`).
* [x] **Task 1.3:** Executar o script no MySQL local (via linha de comando, phpMyAdmin ou MySQL Workbench) e validar a criação e integridade das constraints.
* [x] **Task 1.4:** Gerar a imagem do Diagrama Entidade-Relacionamento (DER) através do Mermaid/MySQL para preenchimento da **Figura 1** no artigo de TCC (armazenada em `documentacao/imagens/figura1_der.png`).

**Critérios de Aceite (Definition of Done - DoD):**
- [x] Banco de dados `sgos_db` criado com tabelas e integridade referencial ativas.
- [x] Tabela `ordens_servico` rejeita inserção de `cliente_id` ou `tecnico_id` inexistentes.
- [x] Dados de teste inseridos com sucesso e consultáveis via `SELECT`.
- [x] Captura do DER gerada em alta resolução (`documentacao/imagens/figura1_der.png`).

---

### SPRINT 2: Backend Core (Estrutura Java, Spring Boot e JPA) - [CONCLUÍDA]
**Meta da Sprint:** Inicializar a arquitetura do servidor Spring Boot, configurar as propriedades de conexão com o banco de dados MySQL e construir o mapeamento objeto-relacional (ORM).
**Validação de Qualidade:** Bateria de testes CT-05 a CT-07 aprovada com 100% PASS (conforme `documentacao/politica_testes.md`).

* [x] **Task 2.1:** Configurar o projeto Spring Boot com dependências essenciais: Spring Web, Spring Data JPA, MySQL Connector e Lombok.
* [x] **Task 2.2:** Configurar o arquivo `sgos-api/src/main/resources/application.properties` com a URL JDBC, credenciais locais e dialeto Hibernate.
* [x] **Task 2.3:** Criar as entidades Java no pacote `com.tcc.sgos.models` (`Usuario.java`, `Cliente.java`, `OrdemServico.java`) utilizando anotações Jakarta (`@Entity`, `@Table`, `@ManyToOne`, `@Enumerated`).
* [x] **Task 2.4:** Criar as interfaces de repositório no pacote `com.tcc.sgos.repositories` (`UsuarioRepository`, `ClienteRepository`, `OrdemServicoRepository`) estendendo `JpaRepository`.
* [x] **Task 2.5:** Executar a aplicação e confirmar nos logs de inicialização a conexão bem-sucedida com o banco MySQL local sem erros de *schema*.

**Critérios de Aceite (Definition of Done - DoD):**
- [x] Aplicação Spring Boot compila e sobe na porta 8080.
- [x] Conexão com o banco de dados `sgos_db` estabelecida com sucesso pelo pool HikariCP.
- [x] Entidades JPA mapeiam fielmente as tabelas do MySQL sem incompatibilidade de tipos.

---

### SPRINT 3: Backend Lógica & Endpoints RESTful
**Meta da Sprint:** Desenvolver a camada de serviços com as regras de negócio do ciclo de atendimento, expor os endpoints RESTful, habilitar CORS e validar os contratos JSON com o Postman.

* [x] **Task 3.1:** Implementar os DTOs (`OrdemServicoRequestDTO`, `StatusUpdateDTO`) para validação de entrada de dados.
* [x] **Task 3.2:** Implementar a camada `OrdemServicoService` contendo a regra de transição de status e validação de existência de técnico e cliente.
* [x] **Task 3.3:** Implementar o controlador `OrdemServicoController` expondo:
  - `GET /api/ordens`: Consulta de ordens com dados relacionados.
  - `GET /api/ordens/{id}`: Detalhe de uma ordem.
  - `POST /api/ordens`: Abertura de nova ordem (retornando `201 Created`).
  - `PUT /api/ordens/{id}/status`: Atualização do status da ordem (retornando `200 OK`).
* [x] **Task 3.4:** Implementar controladores auxiliares para alimentação de formulários: `ClienteController` (`GET /api/clientes`) e `UsuarioController` (`GET /api/usuarios`).
* [x] **Task 3.5:** Configurar a política de CORS global (`@CrossOrigin`) para permitir a integração sem restrições com a camada web em PHP.
* [x] **Task 3.6:** Realizar testes de integração com Postman ou cURL e registrar os prints para as **Figuras 2 e 4** do artigo.

**Critérios de Aceite (Definition of Done - DoD):**
- [x] Todos os endpoints retornam e aceitam payloads JSON conforme contratos da especificação.
- [x] Tentativa de mudar status para valor inválido retorna status HTTP `400 Bad Request`.
- [x] Requisições com Postman retornam `200 OK` com headers `Content-Type: application/json`.
- [x] Prints da Figura 2 (código do Controller) e Figura 4 (Postman com JSON) capturados.

---

### SPRINT 4: Frontend Web (Consumidor PHP & Interface Moderna)
**Meta da Sprint:** Construir a interface gráfica web em PHP consumindo a API REST de forma totalmente desacoplada, oferecendo visualização executiva e formulário de cadastro.

* [x] **Task 4.1:** Desenvolver o módulo cliente HTTP em PHP (`api_client.php`) com funções cURL para requisições `GET`, `POST` e `PUT`.
* [x] **Task 4.2:** Construir a folha de estilo `style.css` com design moderno (Glassmorphism, Dark Slate theme, responsividade e badges dinâmicos de status).
* [x] **Task 4.3:** Criar a página de Dashboard (`index.php`) exibindo:
  - Indicadores rápidos (Total de Ordens, Abertas, Em Andamento, Concluídas).
  - Tabela dinâmica de ordens consumida da API Java com ordenação e status coloridos.
  - Ação rápida de atualização de status.
* [x] **Task 4.4:** Criar a tela/modal de Abertura de OS (`nova_os.php` ou modal dinâmico) consumindo a lista de clientes e técnicos para os campos `<select>`.
* [x] **Task 4.5:** Testar o ciclo completo no navegador (criação de OS -> listagem no dashboard -> transição de status) e capturar a tela final para a **Figura 3** do TCC.

**Critérios de Aceite (Definition of Done - DoD):**
- [x] Aplicação PHP roda localmente via PHP Built-in Server (`php -S localhost:8000`) ou XAMPP.
- [x] PHP consome exclusivamente a API Java via HTTP/cURL (sem conexão direta com o banco MySQL).
- [x] Formulário envia requisições e atualiza a tabela imediatamente após confirmação da API.
- [x] Captura de tela da interface gerada para a Figura 3 do TCC.
