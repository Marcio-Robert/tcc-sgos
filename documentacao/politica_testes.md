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
| **CT-05** | Inicialização do Spring Boot | Java / Spring Boot | Execução da aplicação na porta `8080`. | Boot limpo com log `Started SgosApiApplication in X seconds`. | *A Executar* |
| **CT-06** | Conexão Ativa com o Pool HikariCP | Spring Data JPA | Handshake automático com o banco `sgos_db` via JDBC. | Conexão estabelecida sem exceções de *driver* ou credenciais. | *A Executar* |
| **CT-07** | Mapeamento das Entidades JPA | Hibernate / ORM | Mapeamento das classes `@Entity` com validação de esquema (`validate`). | Entidades Java mapeiam perfeitamente os tipos e relacionamentos das tabelas. | *A Executar* |

---

### SPRINT 3: Lógica de Domínio & Endpoints RESTful
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-08** | Listagem de Ordens via REST | Controller / HTTP | Disparo de requisição `GET /api/ordens`. | Status `200 OK` e Array JSON contendo ordens com objetos aninhados de cliente e técnico. | *A Executar* |
| **CT-09** | Criação de Nova Ordem de Serviço | Controller / HTTP | Disparo de `POST /api/ordens` com payload JSON válido. | Status `201 Created`, registro salvo no MySQL e retornado com ID gerado. | *A Executar* |
| **CT-10** | Transição de Status da OS | Service / HTTP | Disparo de `PUT /api/ordens/{id}/status` com `{"status": "CONCLUIDA"}`. | Status `200 OK` e campo `status` atualizado com sucesso. | *A Executar* |
| **CT-11** | Tratamento de Payload Inválido | Controller Advice | Envio de status inexistente ou campos obrigatórios nulos. | Status `400 Bad Request` com corpo JSON explicativo (sem quebrar a API). | *A Executar* |
| **CT-12** | Liberação de Política de CORS | WebMvcConfigurer | Requisição com cabeçalho `Origin: http://localhost:8000`. | Presença do header `Access-Control-Allow-Origin: *` na resposta. | *A Executar* |

---

### SPRINT 4: Frontend Consumidor & Validação End-to-End (E2E)
| ID | Caso de Teste | Camada / Alvo | Ação Realizada | Resultado Esperado | Status |
| :---: | :--- | :--- | :--- | :--- | :---: |
| **CT-13** | Renderização do Dashboard PHP | PHP / cURL / UI | Acesso ao `http://localhost:8000/index.php`. | Página renderiza métricas e tabela com dados vindos da API Java. | *A Executar* |
| **CT-14** | Submissão de Formulário Web | PHP / Formulário | Preenchimento e envio de "Nova OS" pela tela. | Requisição enviada via POST para o Java, OS cadastrada e tabela atualizada. | *A Executar* |
| **CT-15** | Ação Rápida de Alteração de Status | PHP / Interface | Clique no botão de avançar status na tabela do Dashboard. | Mudança visual imediata do badge de status refletida no banco de dados. | *A Executar* |
| **CT-16** | Resiliência a Backend Indisponível | PHP / Tratamento | Acesso ao PHP com a API Java temporariamente desligada. | Mensagem amigável de alerta de conexão na tela, sem erro fatal (500) no PHP. | *A Executar* |

---

## 3. Procedimento Operacional: Como os Testes São Executados

Ao final de cada Sprint:
1. **Bateria Automatizada Interna:** O Agente de IA executa os comandos, compilações, testes de integração e validações técnicas via terminal.
2. **Atualização da Matriz de Testes:** Os casos de teste correspondentes à Sprint concluída são marcados como **PASS** ou **FAIL** neste documento.
3. **Guia de Homologação do Usuário:** É fornecido um passo a passo curto e objetivo para que você possa abrir o navegador ou ferramenta (Postman/phpMyAdmin) e ver o resultado funcionando com seus próprios olhos.
4. **Critério de Gate (Passagem de Fase):** Uma Sprint só é considerada encerrada se **100% dos Casos de Teste daquela fase estiverem com status PASS**.
