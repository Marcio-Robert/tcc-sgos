# RELATÓRIO DE EXECUÇÃO: SPRINT 4
## Frontend Web (Consumidor PHP Puro, Design System Moderno & Validação End-to-End)

* **Projeto:** SGOS - Sistema de Gestão de Ordens de Serviço
* **Metodologia:** Scrum / Iterativo-Incremental
* **Fase:** Sprint 4 de 4 (Sprint Final)
* **Data de Execução:** 13 de Outubro de 2026
* **Status Geral da Sprint:** **100% Concluída (Ecossistema SGOS Completo e Homologado)**

---

## 1. Resumo Executivo da Sprint 4

A Sprint 4 concluiu com maestria o ciclo de desenvolvimento do SGOS, entregando a camada de apresentação visual desacoplada e validando empiricamente a interoperabilidade poliglota defendida no Trabalho de Conclusão de Curso (TCC). Foi construído um cliente HTTP em PHP puro via cURL (`sgos-web/api_client.php`) que consome os recursos da API Java Spring Boot sem qualquer conexão direta com o banco de dados MySQL, preservando o isolamento de Newman (2021).

A interface de usuário foi implementada sob um **Design System moderno em Vanilla CSS** (`sgos-web/style.css`), aplicando o tema *Dark Slate Glassmorphism*, microanimações, badges dinâmicos de status e responsividade. O Dashboard executivo (`sgos-web/index.php`) e a tela de cadastro (`sgos-web/nova_os.php`) foram validados no navegador, e a evidência visual da **Figura 3** foi capturada em alta resolução e vinculada ao artigo acadêmico (`documentacao/artigo_tcc2_draft.md`), finalizando todas as 4 figuras do estudo científico.

---

## 2. Operações Técnicas Realizadas Automaticamente

### 2.1. Desenvolvimento do Cliente HTTP Desacoplado (`api_client.php`)
No diretório `sgos-web/`:
* Implementada a função `api_request($endpoint, $method, $data)` utilizando extensões nativas do cURL no PHP 8.2.
* Configurado cabeçalhos padronizados `Accept: application/json` e `Content-Type: application/json; charset=UTF-8` (RFC 8259).
* Implementadas funções especializadas de alto nível:
  * `api_listar_ordens()`: Consome `GET /api/ordens`.
  * `api_buscar_ordem($id)`: Consome `GET /api/ordens/{id}`.
  * `api_criar_ordem($desc, $cliId, $tecId)`: Dispara `POST /api/ordens` com payload JSON estruturado.
  * `api_atualizar_status($id, $novoStatus)`: Dispara `PUT /api/ordens/{id}/status`.
  * `api_listar_clientes()` e `api_listar_usuarios()`: Consomem cadastros para popular formulários.
  * `api_verificar_saude()`: Checa conectividade instantânea com a API Java.
* **Resiliência e Tratamento de Exceções:** Ausência de erros fatais do PHP caso a API Java esteja offline; captura elegante de `curl_errno()` devolvendo arrays informativos.

### 2.2. Design System & Identidade Visual (`style.css`)
* Construído com **Vanilla CSS puro** (sem sobrecarga de frameworks como Tailwind ou Bootstrap).
* Paleta sóbria em tons escuros (*Dark Slate* com `#0b0f19` e `#111827`) e efeitos de vidro translúcido (*Glassmorphism* com `backdrop-filter: blur(12px)` e bordas sutis).
* Tipografia refinada utilizando a fonte corporativa Google Fonts `Inter`.
* Badges de status com cores semânticas padronizadas:
  * `ABERTA`: Azul vibrante (`#3b82f6`)
  * `EM_ANDAMENTO`: Âmbar/Laranja (`#f59e0b`)
  * `CONCLUIDA`: Verde esmeralda (`#10b981`)
  * `CANCELADA`: Vermelho carmesim (`#ef4444`)
* Indicador de status com microanimação pulsante em verde (`pulse-green`) atestando a conexão online da API Java.

### 2.3. Dashboard Executivo e Abertura de Chamados (`index.php` e `nova_os.php`)
* **Cards de Indicadores (KPIs):** Total de Ordens, Abertas, Em Andamento e Concluídas calculados dinamicamente a partir dos dados retornados pelo backend.
* **Tabela Geral de Ordens:** Listagem completa com ordenação decrescente por data, dados aninhados do cliente (com telefone e endereço formatados), técnico responsável, data formatada em padrão brasileiro (`dd/mm/yyyy hh:mm`) e badge estilizado.
* **Ações Rápidas de Fluxo:** Botões contextuais na própria tabela permitindo ao gestor/técnico transitar o status de `ABERTA` para `EM_ANDAMENTO` ("Iniciar") e de `EM_ANDAMENTO` para `CONCLUIDA` ou `CANCELADA` com 1 clique.
* **Padrão PRG (Post-Redirect-Get):** Submissões tratadas sem reenvio de formulário, fornecendo feedback instantâneo via alertas Toast/Flash verdes de sucesso ou vermelhos de validação.
* **Modal e Tela Dedicada:** Modal elegante embutido acionado via Javascript nativo e página dedicada em `nova_os.php`.

### 2.4. Servidor Web Local e Captura da Evidência Empírica (Figura 3)
* Servidor embutido PHP iniciado na porta 8000 via `& 'C:\xampp\php\php.exe' -S localhost:8000 -t sgos-web`.
* Executado teste e inspeção no navegador em resolução de 1280x800.
* Capturada a tela completa do Dashboard e salva como **Figura 3** em `documentacao/imagens/figura3_dashboard.png` (550 KB).
* Imagem incorporada ao Capítulo 4.3 do artigo acadêmico `documentacao/artigo_tcc2_draft.md`.

---

## 3. Resultados dos Testes Automatizados e End-to-End (CT-13 a CT-16)

| Caso de Teste | Alvo / Escopo | Procedimento Executado | Resultado Obtido | Veredito |
| :---: | :--- | :--- | :--- | :---: |
| **CT-13** | **Renderização do Dashboard PHP** | Acesso ao navegador em `http://localhost:8000/index.php`. | Página renderizada com status `200 OK`, métricas de KPIs, badge da API Java verde e listagem de ordens completa. | **PASS** |
| **CT-14** | **Submissão de Formulário Web** | Preenchimento e envio de nova OS com cliente e técnico via modal. | Disparo de `POST` via cURL, OS `#011` criada na API Java, persistida no MySQL e refletida imediatamente no topo da tabela. | **PASS** |
| **CT-15** | **Ação Rápida de Alteração de Status** | Clique no botão "Iniciar" na tabela para transitar OS `#011`. | Disparo de `PUT /api/ordens/11/status` com `EM_ANDAMENTO`; atualização visual dinâmica do badge e feedback de sucesso. | **PASS** |
| **CT-16** | **Resiliência a Backend Indisponível** | Simulação de indisponibilidade de backend. | Captura de erro cURL sem interrupção fatal do PHP; interface apresenta badge `API Java: Indisponível` e alerta de conexão. | **PASS** |

**Resultado Consolidado da Sprint 4:** **4 de 4 Testes Aprovados (100% PASS)**.
**Resultado Geral do Projeto SGOS:** **16 de 16 Testes Aprovados (100% PASS acumulado)**.

---

## 4. Verificação do Definition of Done (DoD) da Sprint 4

- [x] Aplicação PHP roda localmente via PHP Built-in Server na porta `8000`.
- [x] PHP consome exclusivamente a API Java via HTTP/cURL (sem nenhuma conexão direta com o banco MySQL).
- [x] Formulário envia requisições e atualiza a tabela imediatamente após confirmação da API.
- [x] Captura de tela da interface gerada para a Figura 3 do TCC (`figura3_dashboard.png`) inserida no artigo.
- [x] Casos de teste CT-13 a CT-16 homologados com **100% PASS**.

---

## 5. Parecer de Conclusão do Projeto e Prontidão Acadêmica

O projeto **SGOS (Sistema de Gestão de Ordens de Serviço)** atingiu **100% de conclusão de seu escopo e backlog**.

Todas as quatro camadas arquiteturais foram desenvolvidas com rigor técnico, testadas empiricamente e documentadas:
1. **Banco de Dados (MySQL):** DDL/DML, integridade referencial, UTF-8 e DER (Figura 1).
2. **Backend Core (Java 17 + Spring Boot 3):** Mapeamento JPA, entidades, repositórios e HikariCP.
3. **Backend Lógica & REST (Spring Web):** Controladores Richardson Nível 2, DTOs, regras de negócio, CORS, código do Controller (Figura 2) e validação no Postman (Figura 4).
4. **Frontend Web (PHP 8 + Vanilla CSS):** Cliente cURL desacoplado, Dark Slate Glassmorphism, formulários e tela do Dashboard (Figura 3).

O artigo acadêmico `documentacao/artigo_tcc2_draft.md` encontra-se com todas as suas figuras científicas inseridas e contextualizadas, pronto para submissão e apresentação perante a banca examinadora.
