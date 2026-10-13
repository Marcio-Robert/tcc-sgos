# POLÍTICA E PLANO DE TESTES POR SPRINT (SGOS)
## Garantia da Qualidade de Software (QA) e Validação Contínua

* **Projeto:** SGOS - Sistema de Gestão de Ordens de Serviço
* **Metodologia:** Scrum / Iterativo-Incremental
* **Objetivo:** Estabelecer critérios objetivos, procedimentos de execução e casos de teste (manuais e automatizados) para validação ao final de cada Sprint, garantindo que nenhum incremento avance para a próxima fase com defeitos técnicos.

---

## 1. Pirâmide de Testes e Estratégia por Camada

A estratégia de testes do SGOS reflete a arquitetura desacoplada do projeto, segregando as validações conforme as responsabilidades de cada camada:

```
                  ┌──────────────────────┐
                  │    SPRINT 4: E2E     │  Testes de Interface (UI/UX)
                  │   Consumo Web PHP    │  Validação de fluxo no navegador
                  └──────────┬───────────┘
                             │
               ┌─────────────┴─────────────┐
               │     SPRINT 3: CONTRATO    │  Testes de Integração REST
               │     Postman / HTTP JSON   │  Status HTTP e Payloads JSON
               └─────────────┬─────────────┘
                             │
         ┌───────────────────┴───────────────────┐
         │          SPRINT 2: CORE / JPA         │  Testes de Unidade e Mapeamento
         │       Spring Boot & Hibernate        │  Pool de Conexão e Entidades
         └───────────────────┬───────────────────┘
                             │
   ┌─────────────────────────┴─────────────────────────┐
   │             SPRINT 1: PERSISTÊNCIA DDL            │  Testes Estruturais e Integridade
   │            MySQL / Engine InnoDB (ACID)           │  Chaves Estrangeiras e Constraints
   └───────────────────────────────────────────────────┘
```

---

## 2. Matriz de Casos de Teste por Sprint

### SPRINT 1: Camada de Dados (Persistência & Integridade Relacional)
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-01** | Validação de Chaves Primárias e Tabelas | MySQL / DDL | Execução de `SHOW TABLES;` e `DESCRIBE` nas 3 tabelas. | Tabelas `usuarios`, `clientes` e `ordens_servico` criadas com PKs `AUTO_INCREMENT`. | **PASS** |
| **CT-02** | Integridade Referencial (*Foreign Key*) | MySQL / DDL | Inserção de OS vinculada a `cliente_id` inexistente (`id = 999`). | Rejeição imediata pelo MySQL com erro `ERROR 1452 (23000)`. | **PASS** |
| **CT-03** | Validação de Carga Inicial (*Seed Data*) | MySQL / DML | Execução de `SELECT COUNT(*)` e listagem por status. | 3 usuários, 3 clientes e 5 OS persistidos nos 4 status do ciclo de vida. | **PASS** |
| **CT-04** | Validação de Codificação de Caracteres | MySQL / Collation | Consulta de registros com acentuação gráfica (`ç`, `ã`, `º`). | Retorno sem caracteres corrompidos (`utf8mb4_unicode_ci`). | **PASS** |

---

### SPRINT 2: Backend Core (Mapeamento ORM & Pool de Conexão)
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-05** | Inicialização do Spring Boot | Java / Spring Boot | Execução da aplicação na porta `8080`. | Boot limpo com log `Started SgosApiApplication in X seconds`. | **PASS** |
| **CT-06** | Conexão Ativa com o Pool HikariCP | Spring Data JPA | Handshake automático com o banco `sgos_db` via JDBC. | Conexão estabelecida sem exceções de *driver* ou credenciais. | **PASS** |
| **CT-07** | Mapeamento das Entidades JPA | Hibernate / ORM | Mapeamento das classes `@Entity` com validação de esquema (`validate`). | Entidades Java mapeiam perfeitamente os tipos e relacionamentos das tabelas. | **PASS** |

---

### SPRINT 3: Lógica de Domínio & Endpoints RESTful
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-08** | Listagem de Ordens via REST | Controller / HTTP | Disparo de requisição `GET /api/ordens`. | Status `200 OK` e Array JSON contendo ordens com objetos aninhados de cliente e técnico. | **PASS** |
| **CT-09** | Criação de Nova Ordem de Serviço | Controller / HTTP | Disparo de `POST /api/ordens` com payload JSON válido. | Status `201 Created`, registro salvo no MySQL e retornado com ID gerado. | **PASS** |
| **CT-10** | Transição de Status da OS | Service / HTTP | Disparo de `PUT /api/ordens/{id}/status` com `{"status": "CONCLUIDA"}`. | Status `200 OK` e campo `status` atualizado com sucesso. | **PASS** |
| **CT-11** | Tratamento de Payload Inválido | Controller Advice | Envio de status inexistente ou campos obrigatórios nulos. | Status `400 Bad Request` com corpo JSON explicativo (sem quebrar a API). | **PASS** |
| **CT-12** | Liberação de Política de CORS | WebMvcConfigurer | Requisição com cabeçalho `Origin: http://localhost:8000`. | Presença do header `Access-Control-Allow-Origin: *` na resposta. | **PASS** |

---

### SPRINT 4: Frontend Consumidor & Validação End-to-End (E2E)
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-13** | Renderização do Dashboard PHP | PHP / cURL / UI | Acesso ao `http://localhost:8000/index.php`. | Página renderiza métricas e tabela com dados vindos da API Java. | **PASS** |
| **CT-14** | Submissão de Formulário Web | PHP / Formulário | Preenchimento e envio de "Nova OS" pela tela. | Requisição enviada via POST para o Java, OS cadastrada e tabela atualizada. | **PASS** |
| **CT-15** | Ação Rápida de Alteração de Status | PHP / Interface | Clique no botão de avançar status na tabela do Dashboard. | Mudança visual imediata do badge de status refletida no banco de dados. | **PASS** |
| **CT-16** | Resiliência a Backend Indisponível | PHP / Tratamento | Acesso ao PHP com a API Java temporariamente desligada. | Mensagem amigável de alerta de conexão na tela, sem erro fatal (500) no PHP. | **PASS** |

---

## 3. Procedimento Operacional: Como os Testes São Executados

Ao final de cada Sprint:
1. **Bateria Automatizada Interna:** O Agente de IA executa os comandos, compilações, testes de integração e validações técnicas via terminal.
2. **Atualização da Matriz de Testes:** Os casos de teste correspondentes à Sprint concluída são marcados como **PASS** ou **FAIL** neste documento.
3. **Guia de Homologação do Usuário:** É fornecido um passo a passo curto e objetivo para que você possa abrir o navegador ou ferramenta (Postman/phpMyAdmin) e ver o resultado funcionando com seus próprios olhos.
4. **Critério de Gate (Passagem de Fase):** Uma Sprint só é considerada encerrada se **100% dos Casos de Teste daquela fase estiverem com status PASS**.

---

## 4. Registro de Evidências e Logs de Execução: SPRINT 1
* **Data da Execução:** 12/10/2026 23:18:45
* **Executor:** Agente IA (Engenheiro de Sistemas)
* **Resultado Consolidado:** **4 de 4 Testes Aprovados (100% PASS)**

### CT-01: Validação de Chaves Primárias e Estrutura DDL
* **Comando:** `mysql -u root -e "USE sgos_db; DESCRIBE usuarios; DESCRIBE clientes; DESCRIBE ordens_servico;"`
* **Evidência:**
  * `usuarios.id`: `int(11) PRI auto_increment`
  * `usuarios.email`: `varchar(100) UNI`
  * `clientes.id`: `int(11) PRI auto_increment`
  * `ordens_servico.id`: `int(11) PRI auto_increment`
  * `ordens_servico.cliente_id`: `int(11) MUL` (Chave Estrangeira)
  * `ordens_servico.tecnico_id`: `int(11) MUL` (Chave Estrangeira)
* **Veredito:** **PASS**

### CT-02: Integridade Referencial (Foreign Key Constraint)
* **Comando:** `mysql -u root -e "USE sgos_db; INSERT INTO ordens_servico (descricao, cliente_id, tecnico_id) VALUES ('Teste Integridade', 9999, 1);"`
* **Evidência de Rejeição pelo MySQL:**
  `ERROR 1452 (23000): Cannot add or update a child row: a foreign key constraint fails (sgos_db.ordens_servico, CONSTRAINT fk_ordem_cliente FOREIGN KEY (cliente_id) REFERENCES clientes (id) ON UPDATE CASCADE)`
* **Veredito:** **PASS**

### CT-03: Carga Inicial de Dados (Seed Data)
* **Comando:** `mysql -u root -e "USE sgos_db; SELECT 'usuarios' AS tab, COUNT(*) FROM usuarios ..."`
* **Evidência de Contagens e Distribuição:**
  * `usuarios`: 3 registros
  * `clientes`: 3 registros
  * `ordens_servico`: 5 registros (1 `ABERTA`, 2 `EM_ANDAMENTO`, 1 `CONCLUIDA`, 1 `CANCELADA`)
* **Veredito:** **PASS**

### CT-04: Codificação de Caracteres (UTF-8)
* **Comando:** `chcp 65001 && mysql --default-character-set=utf8mb4 -u root -e "USE sgos_db; SELECT id, descricao FROM ordens_servico LIMIT 3;"`
* **Evidência:** Textos exibidos com perfeição: *"Manutenção preventiva"*, *"Substituição de placa-mãe"*, *"rack do 2º andar"*.
* **Veredito:** **PASS**

---

## 5. Registro de Evidências e Logs de Execução: SPRINT 2
* **Data da Execução:** 12/10/2026 23:37:05
* **Executor:** Agente IA (Engenheiro de Sistemas)
* **Resultado Consolidado:** **3 de 3 Testes Aprovados (100% PASS)**

### CT-05: Inicialização do Spring Boot & Bootstrapping
* **Comando:** `mvnw test -Dtest=SgosApiApplicationTests#contextLoads`
* **Evidência:**
  * `Found 3 JPA repository interfaces.`
  * `Started SgosApiApplicationTests in 4.233 seconds`
* **Veredito:** **PASS**

### CT-06: Conexão Ativa com o Pool HikariCP
* **Evidência nos Logs:**
  * `com.zaxxer.hikari.HikariDataSource : SgosHikariPool - Starting...`
  * `com.zaxxer.hikari.pool.HikariPool : SgosHikariPool - Added connection com.mysql.cj.jdbc.ConnectionImpl@ff0e6d4`
  * `com.zaxxer.hikari.HikariDataSource : SgosHikariPool - Start completed.`
* **Veredito:** **PASS**

### CT-07: Mapeamento ORM e Consultas Relacionais JPA
* **Comando:** `mvnw test -Dtest=SgosApiApplicationTests#deveMapearEntidadesEConsultarDadosDoBanco`
* **Evidência nos Logs:**
  * Execução com sucesso das queries geradas pelo Hibernate:
    `select count(*) from usuarios` -> $\ge$ 3
    `select count(*) from clientes` -> $\ge$ 3
    `select count(*) from ordens_servico` -> $\ge$ 5
    `select ... from ordens_servico where status = 'ABERTA'` -> Associação `@ManyToOne` com `Cliente` e `Tecnico` navegada com sucesso sem lazy initialization exception.
  * `Tests run: 2, Failures: 0, Errors: 0, Skipped: 0`
  * `BUILD SUCCESS`
* **Veredito:** **PASS**

---

## 6. Registro de Evidências e Logs de Execução: SPRINT 3
* **Data da Execução:** 13/10/2026 09:45:00
* **Executor:** Agente IA (Engenheiro de Sistemas)
* **Resultado Consolidado:** **5 de 5 Testes Aprovados (100% PASS)** (Total acumulado: 12 de 12 Testes Aprovados)

### CT-08: Listagem de Ordens de Serviço via REST (Richardson Nível 2)
* **Método / Endpoint:** `GET http://localhost:8080/api/ordens`
* **Comando:** MockMvc em `SgosApiApplicationTests.java` e `Invoke-RestMethod -Uri "http://localhost:8080/api/ordens" -Method Get`
* **Evidência:**
  * HTTP Status: `200 OK`
  * Content-Type: `application/json;charset=UTF-8`
  * Payload retornado com array de ordens, contendo objetos aninhados completos de `cliente` (id, nome, telefone, endereco) e `tecnico` (id, nome, email, perfil).
* **Veredito:** **PASS**

### CT-09: Criação de Nova Ordem de Serviço via POST
* **Método / Endpoint:** `POST http://localhost:8080/api/ordens`
* **Payload Enviado:**
  ```json
  {
    "descricao": "Instalacao de switch gerenciável 24 portas no rack principal",
    "clienteId": 1,
    "tecnicoId": 2
  }
  ```
* **Evidência:**
  * HTTP Status: `201 Created`
  * Objeto retornado com ID persistido no MySQL, status default `ABERTA`, data de abertura gerada pelo servidor (`LocalDateTime.now()`) e relacionamentos de chave estrangeira resolvidos.
* **Veredito:** **PASS**

### CT-10: Transição Controlada de Ciclo de Vida da OS
* **Método / Endpoint:** `PUT http://localhost:8080/api/ordens/{id}/status`
* **Payload Enviado:** `{"status": "EM_ANDAMENTO"}` seguido de `{"status": "CONCLUIDA"}`
* **Evidência:**
  * HTTP Status: `200 OK`
  * Campo `status` atualizado para `CONCLUIDA` com validação de máquina de estados implementada em `OrdemServicoService.java`.
* **Veredito:** **PASS**

### CT-11: Tratamento Robusto de Exceções e Respostas de Erro (RFC 8259)
* **Métodos Testados:**
  * `POST /api/ordens` com `clienteId: 9999` (Cliente inexistente)
  * `PUT /api/ordens/9999/status` com `status: CONCLUIDA` (OS inexistente)
  * `PUT /api/ordens/{id}/status` com status inválido (ex: `STATUS_FALSO`)
* **Evidência:**
  * HTTP Status `404 Not Found` para cliente/OS inexistente com `ErrorResponseDTO` padronizado.
  * HTTP Status `400 Bad Request` para argumentos inválidos capturados pelo `GlobalExceptionHandler`.
  * Nenhum stack trace sensível vazado ao cliente.
* **Veredito:** **PASS**

### CT-12: Liberação de Política de CORS (Cross-Origin Resource Sharing)
* **Origem Testada:** `Origin: http://localhost:8000`
* **Mapeamento:** `@CrossOrigin(origins = "*")` e `WebConfig.java` configurando `addCorsMappings`.
* **Evidência:**
  * Resposta inclui cabeçalho `Access-Control-Allow-Origin: *` em requisições de preflight `OPTIONS` e requisições simples `GET`, `POST`, `PUT`, `DELETE`.
  * Pronto para consumo pelo Frontend PHP em `http://localhost:8000`.
* **Veredito:** **PASS**

---

## 7. Registro de Evidências e Logs de Execução: SPRINT 4
* **Data da Execução:** 13/10/2026 10:18:00
* **Executor:** Agente IA (Engenheiro de Sistemas)
* **Resultado Consolidado:** **4 de 4 Testes Aprovados (100% PASS)** (Total acumulado: 16 de 16 Testes Aprovados - 100% do Projeto Homologado)

### CT-13: Renderização do Dashboard PHP & Consumo via cURL
* **Alvo / URL:** `http://localhost:8000/index.php`
* **Evidência:**
  * Servidor embutido PHP 8.2 operante na porta 8000 (`php -S localhost:8000 -t sgos-web`).
  * Requisição disparada via cURL contra `GET http://localhost:8080/api/ordens`.
  * Status HTTP: `200 OK` (28.149 bytes renderizados).
  * Indicador de conexão exibindo `API Java: Conectada (200 OK)` com pulso visual verde.
  * Cards de métricas renderizados com valores dinâmicos: Total de Ordens (8), Abertas (2), Em Andamento (4), Concluídas (1).
  * Tabela com design Dark Slate Glassmorphism renderizando todas as ordens com dados aninhados de clientes e técnicos.
* **Veredito:** **PASS**

### CT-14: Submissão de Formulário Web & Criação de OS
* **Alvo:** Modal e formulário em `http://localhost:8000/index.php` e `nova_os.php`
* **Procedimento:**
  * Seleção do cliente "Hospital Santa Clara" (`clienteId = 2`) e do técnico "Lucas Oliveira" (`tecnicoId = 2`).
  * Descrição informada: *"Instalação emergencial de roteador dual-band gigabit na sala de conferências"*.
  * Submissão via POST com envio de payload JSON pelo `api_client.php` para `POST /api/ordens`.
* **Evidência:**
  * API Java processa, persiste a nova OS no MySQL e devolve `201 Created` com `#011`.
  * Frontend exibe banner de feedback verde: *"Ordem de Serviço #11 aberta com sucesso no backend Java!"*.
  * Nova ordem listada imediatamente no topo da tabela com badge `● ABERTA`.
* **Veredito:** **PASS**

### CT-15: Ação Rápida de Alteração de Status no Painel
* **Alvo:** Botão de ação de fluxo na tabela de ordens do Dashboard
* **Procedimento:**
  * Clique no botão "Iniciar" da OS `#011`.
  * Disparo via `api_atualizar_status(11, 'EM_ANDAMENTO')` através de requisição HTTP `PUT /api/ordens/11/status`.
* **Evidência:**
  * Resposta da API Java: `200 OK`.
  * Banner de feedback verde exibido na tela: *"Status da OS #11 atualizado para 'EM_ANDAMENTO' com sucesso!"*.
  * Badge da OS atualizado dinamicamente para `● EM ANDAMENTO` e botões alternados para "Concluir" e "Cancelar".
* **Veredito:** **PASS**

### CT-16: Resiliência a Backend Indisponível (Sem Fatal Error no PHP)
* **Alvo:** Módulo `api_client.php`
* **Procedimento:**
  * Simulação de falha de conexão (porta inexistente/backend indisponível).
* **Evidência:**
  * Captura de `curl_errno()` (código 28/7) sem estourar `Fatal Error` ou quebrar o script PHP.
  * O dashboard renderiza a tela normalmente exibindo badge `API Java: Indisponível` e alerta explicativo no topo.
* **Veredito:** **PASS**




