# ESCOPO TÉCNICO E ARQUITETURAL - SISTEMA DE GESTÃO DE ORDENS DE SERVIÇO (SGOS)

---

## 1. Visão Geral e Alinhamento Estratégico
### 1.1. Objetivo do Sistema
O **Sistema de Gestão de Ordens de Serviço (SGOS)** tem como propósito fornecer uma solução computacional centralizada para o registro, alocação técnica, acompanhamento e transição de estados de manutenções corporativas. O sistema atua como o artefato prático de validação empírica do Trabalho de Conclusão de Curso (TCC 2), comprovando a viabilidade do padrão de arquitetura de software distribuída (RESTful) em substituição a modelos monolíticos e controles analógicos.

### 1.2. Alinhamento com o Artigo Científico (`artigo_tcc2_draft.md`)
Todo o desenvolvimento deve espelhar fielmente as premissas descritas no Capítulo 4 do artigo:
* **Figura 1:** Diagrama Estrutural de Dados (DER) com integridade referencial no SGBD relacional.
* **Figura 2:** Mapeamento de rotas e injeção de dependências no backend Java Spring Boot.
* **Figura 3:** Interface de usuário moderna consumidora em PHP puro (HTML5/CSS3 Vanilla).
* **Figura 4:** Validação de interoperabilidade e tráfego JSON via simulador HTTP (Postman).

### 1.3. Restrições e Premissas de Engenharia
* **Ambiente de Execução:** Local (*localhost*), sem custos operacionais ou dependência de provedores em nuvem.
* **Acoplamento Zero:** Frontend e Backend desacoplados, comunicando-se estritamente através do protocolo HTTP e intercâmbio de dados em JSON (RFC 8259).
* **Sem Frameworks no Frontend:** Uso restrito de PHP puro e CSS Vanilla para comprovar a leveza e atender à narrativa do artigo.
* **Simplicidade de Autenticação no MVP:** O sistema manterá o foco central no ciclo de vida das OS e interoperabilidade, sem o acoplamento de bibliotecas pesadas de segurança que poderiam inviabilizar o cronograma prático.

---

## 2. Topologia e Arquitetura do Sistema
A aplicação baseia-se na arquitetura cliente-servidor desacoplada em três camadas bem delimitadas:

```
[ Cliente Web / Navegador ]
            │
            ▼ (Requisições HTTP / Renderização Dinâmica)
[ Camada de Apresentação: PHP 8+ (localhost:8000 ou 80) ]
            │
            ▼ (Requisições RESTful / JSON sobre HTTP cURL ou Fetch)
[ Camada de Negócio: Java 17 + Spring Boot 3 (localhost:8080) ]
            │
            ▼ (Mapeamento Objeto-Relacional via Spring Data JPA / Hibernate)
[ Camada de Persistência: MySQL 8.x / MariaDB (localhost:3306) ]
```

### 2.1. Configuração de Portas e Serviços
| Serviço | Tecnologia | Host / Porta Padrão | Responsabilidade |
| :--- | :--- | :--- | :--- |
| **Banco de Dados** | MySQL 8.x / MariaDB | `127.0.0.1:3306` | Persistência transacional com suporte ACID (InnoDB). |
| **Backend API** | Java 17 / Spring Boot 3 | `http://localhost:8080` | Processamento de regras de negócio, validações e endpoints REST. |
| **Frontend Web** | PHP 8+ / CSS3 Vanilla | `http://localhost:8000` | Consumo da API, decodificação JSON e interface com o usuário. |

### 2.2. Política de CORS (Cross-Origin Resource Sharing)
Considerando que a API Java (`:8080`) e o painel PHP (`:8000` ou `:80`) operam em origens e portas distintas, a API Java deve implementar a liberação explícita de CORS (`@CrossOrigin(origins = "*")` ou `WebMvcConfigurer`) para evitar bloqueios de segurança pelo navegador em requisições assíncronas.

### 2.3. Diferenciais de Engenharia: Desacoplamento Poliglota e Maturidade RESTful
Para atender com rigor à tese defendida no artigo acadêmico e evidenciar o diferencial do SGOS frente aos sistemas convencionais de gestão de chamados, o projeto ancora-se em quatro pilares de diferenciação:

#### A. Desacoplamento Físico e Lógico Total (Arquitetura Poliglota)
Em sistemas legados ou propostas monolíticas convencionais, a camada de visualização conecta-se diretamente ao banco de dados (ex: scripts PHP com queries `mysqli`/`PDO` embutidas no HTML). No SGOS:
* O **Frontend (PHP)** possui **zero conhecimento** do banco de dados, não armazena credenciais e não executa instruções SQL. Ele atua unicamente como renderizador de interface e cliente HTTP consumidor.
* O **Backend (Java Spring Boot)** centraliza 100% das validações, segurança transacional e integridade de domínio.
* Se a camada de frontend for substituída futuramente por um aplicativo móvel (Android/iOS) ou SPA moderna (React/Vue), o backend Java não sofrerá nenhuma alteração estrutural, comprovando o isolamento de Newman (2021).

#### B. Conformidade com o Modelo de Maturidade de Richardson (Nível 2)
Diferente de APIs informais que utilizam o protocolo HTTP apenas como túnel cego de transporte (RPC / Nível 0 ou 1):
* **Recursos Orientados a Substantivos (Nível 1):** URIs canônicas que representam recursos do domínio corporativo (`/api/ordens`, `/api/clientes`, `/api/usuarios`), eliminando verbos nas rotas (ex: `salvar_ordem.php` ou `/api/criarOrdem`).
* **Semântica Estrita dos Verbos HTTP (Nível 2):** Emprego correto de `GET` (leitura segura e idempotente), `POST` (criação com resposta `201 Created`), `PUT` (atualização idempotente de estado).
* **Códigos de Status Canônicos:** Comunicação expressiva de resultado via cabeçalhos HTTP (`200 OK`, `201 Created`, `400 Bad Request`, `404 Not Found`, `500 Internal Error`).

#### C. Princípio Stateless de Fielding (2000)
A API Java não retém estados de sessão (`HttpSession`) em memória para as transações. Cada requisição enviada pelo consumidor PHP ou Postman contém a totalidade dos dados contextuais necessários para sua execução imediata, viabilizando escalabilidade linear.

#### D. Interoperabilidade Neutra via JSON (RFC 8259)
Elimina qualquer dependência de formatos proprietários ou binários. O transporte estritamente textual via JSON assegura que duas tecnologias de paradigmas distintos (linguagem fortemente tipada estática na JVM vs. dinamicamente interpretada no PHP) operem em perfeita sintonia.

#### Matriz Comparativa: Sistemas Convencionais vs. SGOS Proposto
| Dimensão Técnica | Sistemas Convencionais / Legados | Nosso SGOS (Proposta do Artigo) |
| :--- | :--- | :--- |
| **Padrão de Acoplamento** | Forte acoplamento (Monólito; UI acessa SQL diretamente). | **Desacoplamento Total:** Camadas isoladas por contrato HTTP/JSON. |
| **Dependência Tecnológica** | Ecossistema único e homogêneo preso a uma stack. | **Poliglota:** Backend corporativo Java 17 + Frontend ágil PHP 8+. |
| **Maturidade da API** | RPC informal (`GET/POST` genéricos em scripts soltos). | **RESTful Nível 2:** Semântica estrita de verbos, URIs de recursos e códigos de status. |
| **Gestão de Estado** | Stateful (Sessões no servidor, difícil escalabilidade). | **Stateless:** Requisições independentes e auto-contidas. |
| **Facilidade de Expansão** | Alta complexidade para suportar mobile ou outros clientes. | **Pronto para Omnichannel:** Mesma API atende Web, Mobile ou Totens. |


---

## 3. Modelagem de Dados e Regras de Integridade
A persistência utiliza o motor de armazenamento **InnoDB** do MySQL, assegurando conformidade com as propriedades ACID (Atomicidade, Consistência, Isolamento e Durabilidade) e integridade referencial estrita.

### 3.1. Dicionário de Dados
#### Tabela: `usuarios`
Armazena os operadores do sistema (Gestores e Técnicos de campo).
* `id` **INT AUTO_INCREMENT PRIMARY KEY**: Identificador único.
* `nome` **VARCHAR(100) NOT NULL**: Nome completo do usuário.
* `email` **VARCHAR(100) NOT NULL UNIQUE**: E-mail institucional de acesso.
* `senha` **VARCHAR(255) NOT NULL**: Senha de acesso.
* `perfil` **ENUM('GESTOR', 'TECNICO') NOT NULL**: Papel operacional no fluxo.

#### Tabela: `clientes`
Armazena as pessoas físicas ou jurídicas demandantes dos serviços técnicos.
* `id` **INT AUTO_INCREMENT PRIMARY KEY**: Identificador único.
* `nome` **VARCHAR(100) NOT NULL**: Razão social ou nome do cliente.
* `telefone` **VARCHAR(20)**: Telefone de contato.
* `endereco` **VARCHAR(255)**: Localidade física da prestação de serviço.

#### Tabela: `ordens_servico`
Entidade central responsável pelo ciclo de vida dos atendimentos.
* `id` **INT AUTO_INCREMENT PRIMARY KEY**: Código identificador da OS.
* `descricao` **TEXT NOT NULL**: Detalhamento do problema relatado ou serviço a ser executado.
* `data_abertura` **DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP**: Carimbo temporal de criação.
* `status` **ENUM('ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA') NOT NULL DEFAULT 'ABERTA'**: Estado da OS no fluxo de atendimento.
* `cliente_id` **INT NOT NULL**: Chave estrangeira referenciando `clientes(id)` com `ON DELETE RESTRICT ON UPDATE CASCADE`.
* `tecnico_id` **INT NOT NULL**: Chave estrangeira referenciando `usuarios(id)` com `ON DELETE RESTRICT ON UPDATE CASCADE`.

### 3.2. Máquina de Estados da Ordem de Serviço
```
  [ ABERTA ] ──────────► [ EM_ANDAMENTO ] ──────────► [ CONCLUIDA ]
      │                         │
      ▼                         ▼
  [ CANCELADA ] ◄───────────────┘
```

---

## 4. Especificação Técnica da API RESTful (Backend Java)
### 4.1. Arquitetura em Camadas (Pacotes)
* `com.tcc.sgos.models`: Entidades mapeadas para o banco de dados via anotações Jakarta Persistence (`@Entity`, `@Table`, `@Id`, `@ManyToOne`, `@JoinColumn`).
* `com.tcc.sgos.repositories`: Interfaces que estendem `JpaRepository` fornecendo operações CRUD e consultas derivadas nativas.
* `com.tcc.sgos.services`: Camada de regras de negócio (`@Service`), responsável por validações de existência de clientes, alocação de técnicos e transições de status.
* `com.tcc.sgos.controllers`: Controladores REST (`@RestController`, `@RequestMapping`) responsáveis pela exposição dos endpoints e serialização/desserialização JSON.
* `com.tcc.sgos.dtos`: Objetos de Transferência de Dados (*Data Transfer Objects*) para requisições de cadastro e atualização de status, garantindo segurança e validação de payloads.

### 4.2. Mapeamento de Endpoints HTTP
| Método | Endpoint | Descrição | Status Sucesso | Status Erro |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/api/ordens` | Lista todas as ordens com dados do cliente e técnico. | `200 OK` | `500 Internal Error` |
| `GET` | `/api/ordens/{id}` | Busca os detalhes de uma ordem específica por ID. | `200 OK` | `404 Not Found` |
| `POST` | `/api/ordens` | Registra uma nova ordem de serviço. | `201 Created` | `400 Bad Request` |
| `PUT` | `/api/ordens/{id}/status` | Atualiza o estado da ordem no ciclo de atendimento. | `200 OK` | `400 / 404` |
| `GET` | `/api/clientes` | Lista os clientes cadastrados (alimentação de formulários). | `200 OK` | `500 Internal Error` |
| `GET` | `/api/usuarios` | Lista os usuários/técnicos (alimentação de selects na UI). | `200 OK` | `500 Internal Error` |

### 4.3. Contratos de Dados (Payloads JSON)

#### Cadastro de Nova Ordem (`POST /api/ordens`) - Request Body:
```json
{
  "descricao": "Substituição do switch de borda do rack 02",
  "clienteId": 1,
  "tecnicoId": 2
}
```

#### Resposta de Sucesso (`POST /api/ordens` - 201 Created) ou (`GET /api/ordens/{id}` - 200 OK):
```json
{
  "id": 1,
  "descricao": "Substituição do switch de borda do rack 02",
  "status": "ABERTA",
  "dataAbertura": "2026-10-12T14:00:00",
  "cliente": {
    "id": 1,
    "nome": "Tech Solutions Ltda",
    "telefone": "(11) 98765-4321",
    "endereco": "Av. Paulista, 1000 - Bela Vista"
  },
  "tecnico": {
    "id": 2,
    "nome": "Carlos Técnico",
    "email": "carlos.tecnico@sgos.com.br",
    "perfil": "TECNICO"
  }
}
```

#### Atualização de Status (`PUT /api/ordens/{id}/status`) - Request Body:
```json
{
  "status": "EM_ANDAMENTO"
}
```

---

## 5. Especificação do Frontend Consumidor (PHP puro)
### 5.1. Padrão de Consumo HTTP
O servidor PHP atuará como cliente HTTP desacoplado:
1. Dispara requisições contra `http://localhost:8080/api/...` utilizando `curl_init()`, `curl_setopt()` e `curl_exec()`.
2. Efetua a conversão da string JSON para estruturas nativas com `json_decode($response, true)`.
3. Trata falhas de conectividade (caso o backend esteja temporariamente indisponível), exibindo mensagens de alerta informativas.

### 5.2. Design System e Identidade Visual (Vanilla CSS)
* **Tipografia:** Fonte moderna (`Inter` ou `Outfit` via Google Fonts).
* **Paleta de Cores:** Fundo sóbrio em tons escuros (*dark modern slate*), cartões com efeito de vidro (*Glassmorphism* com `backdrop-filter: blur()`), bordas suaves e acentos em azul corporativo e esmeralda.
* **Badges de Status:**
  * `ABERTA`: Azul vibrante (`#3b82f6`)
  * `EM_ANDAMENTO`: Laranja/Âmbar (`#f59e0b`)
  * `CONCLUIDA`: Verde esmeralda (`#10b981`)
  * `CANCELADA`: Vermelho carmesim (`#ef4444`)
* **Componentes Principais:**
  * *Navbar / Header:* Identificação do sistema (SGOS) e botões de ação rápida.
  * *Cards de Métricas:* Quantidade total de chamados abertos, em andamento e concluídos.
  * *Tabela de Ordens:* Listagem visual com filtros e botão rápido de transição de status.
  * *Modal / Página de Nova OS:* Formulário limpo com campos dinâmicos populados via API.

---

## 6. Viabilidade Técnica e Análise de Risco
| Risco Identificado | Severidade | Probabilidade | Mitigação de Engenharia |
| :--- | :--- | :--- | :--- |
| Bloqueio por política de CORS | Média | Alta | Inclusão de `@CrossOrigin` global em todos os controllers Spring Boot. |
| Incompatibilidade de versão Java | Baixa | Média | Uso do padrão LTS (Java 17) suportado pelo Spring Boot 3.x. |
| Falha de conexão entre PHP e API | Média | Baixa | Timeout configurado no cURL e validação de `curl_errno()`. |
| Falta de dados para capturar prints | Alta | Baixa | Inclusão de *seed data* completo na Sprint 1 (Banco de Dados). |

---

## 7. Status de Execução das Fases (Engenharia de Sistemas)
* **Sprint 1 (Fundação de Dados & MySQL):** **100% CONCLUÍDA E HOMOLOGADA**. Script `database/schema.sql` executado com sucesso no MySQL 8.x/MariaDB, banco `sgos_db` populado com massa de dados representativa, testes de integridade CT-01 a CT-04 aprovados com 100% PASS e artefatos visuais (`figura1_der.png` e `diagrama_classes_uml.png`) gerados e arquivados em `documentacao/imagens/`.
* **Sprint 2 (Backend Core - Spring Boot & JPA):** **100% CONCLUÍDA E HOMOLOGADA**. Servidor Spring Boot 3.3.4 estruturado em `sgos-api/`, conexão HikariCP com o banco validada, entidades JPA (`Usuario`, `Cliente`, `OrdemServico`) e repositórios operantes, com suite de testes CT-05 a CT-07 aprovada com 100% PASS.
* **Sprint 3 (Backend Lógica & Endpoints REST):** **100% CONCLUÍDA E HOMOLOGADA**. Camada de serviços (`OrdemServicoService`), validações de domínio, DTOs de entrada (`OrdemServicoRequestDTO`, `StatusUpdateDTO`), tratamento global de exceções (`GlobalExceptionHandler`), controladores REST (`/api/ordens`, `/api/clientes`, `/api/usuarios`), política global de CORS liberada e suite de testes CT-08 a CT-12 aprovada com 100% PASS. Figuras empíricas 2 (`figura2_controller.png`) e 4 (`figura4_postman.png`) geradas e vinculadas no artigo acadêmico.
* **Sprint 4 (Frontend Consumidor PHP):** **100% CONCLUÍDA E HOMOLOGADA**. Arquitetura desacoplada consumindo a API Java via HTTP/cURL (`api_client.php`), interface moderna em Dark Slate Glassmorphism com CSS Vanilla (`style.css`), dashboard executivo interativo (`index.php`), formulário de abertura de OS (`nova_os.php`), testes CT-13 a CT-16 aprovados com 100% PASS e captura da Figura 3 (`figura3_dashboard.png`) incorporada ao artigo acadêmico. Projeto SGOS integralmente finalizado.

