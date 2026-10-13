# ESCOPO TÉCNICO E ARQUITETURAL - FASE 2: APRIMORAMENTO EMPRESARIAL & ESCALA
## SGOS Enterprise: Arquitetura Multi-Tenant, Hierarquias RBAC e Extensibilidade Dinâmica

---

## 1. Visão Geral e Alinhamento Estratégico da Fase 2

### 1.1. Propósito da Fase 2
A **Fase 1** (homologada nas Sprints 1 a 4) cumpriu seu objetivo científico ao validar a arquitetura distribuída desacoplada (Java Spring Boot + PHP + MySQL) para o TCC 2. 
A **Fase 2 (Aprimoramento Empresarial)** tem como propósito elevar o SGOS a um **nível de produto de mercado (*Enterprise / SaaS Ready*)**, capacitando a plataforma para operar sob **escala corporativa multi-empresa (*Multi-Tenancy*)**, com rigoroso isolamento de dados, matriz hierárquica de controle de acesso (RBAC) e **motor de extensibilidade dinâmica** para personalização de tabelas e campos por administradores corporativos.

### 1.2. Diretrizes de Engenharia da Fase 2
* **Multi-Tenancy com Isolamento Lógico Estrito:** Cada empresa possui seus próprios dados, usuários, clientes, ordens de serviço e configurações, sem risco de vazamento cruzado (*cross-tenant data leakage*).
* **Agnóstico a Nicho com Base Padrão:** Manter entidades essenciais padronizadas (Empresas, Usuários, Clientes, Ordens de Serviço, Histórico/Auditoria) e permitir a customização de fluxos e atributos para atender desde provedores de TI e manutenção predial até indústrias e climatização.
* **Extensibilidade Dinâmica sem Quebra de Schema:** Administradores de cada empresa podem criar campos e tabelas personalizadas através de um mecanismo híbrido relacional/metadados (*Entity-Attribute-Value* com validação JSON), sem exigir migrações DDL em tempo de execução no banco de dados.
* **Desacoplamento Poliglota Preservado:** A API Java Spring Boot continua como a autoridade exclusiva de negócio e segurança; a interface PHP consome os recursos via contratos RESTful (RFC 8259).

---

## 2. Arquitetura Multi-Tenant e Isolamento de Dados

### 2.1. Estratégia de Tenancy: *Shared Database, Shared Schema com Discriminação Lógica*
Para conciliar economia de recursos locais, escalabilidade e manutenibilidade:
1. Todas as entidades de negócio recebem a chave estrangeira obrigatória `empresa_id`.
2. Em tempo de execução, a API Java injeta automaticamente o filtro de tenant nas consultas e gravações através de interceptores e *Aspect-Oriented Programming* (AOP / Spring Data Filters).
3. Nenhuma consulta de um usuário de uma empresa `X` consegue visualizar ou manipular registros pertencentes à empresa `Y`.

```
┌────────────────────────────────────────────────────────────────────────┐
│                        SGOS ENTERPRISE PLATFORM                        │
├────────────────────────────────────────────────────────────────────────┤
│  [ EMPRESA A (Tech Solutions) ]        [ EMPRESA B (Hospital Care) ]   │
│  - Usuários (Gestor, Técnicos)         - Usuários (Gestor, Técnicos)   │
│  - Clientes da Empresa A               - Clientes da Empresa B         │
│  - Ordens da Empresa A                 - Ordens da Empresa B           │
│  - Campos Personalizados de TI         - Campos Personalizados de Saúde│
└───────────────────────────────────┬────────────────────────────────────┘
                                    │
                                    ▼
┌────────────────────────────────────────────────────────────────────────┐
│      API RESTful JAVA (Filtro Automático por Contexto de Tenant)       │
├────────────────────────────────────────────────────────────────────────┤
│                 BANCO DE DADOS RELACIONAL COMPARTILHADO                │
└────────────────────────────────────────────────────────────────────────┘
```

---

## 3. Matriz Hierárquica e Controle de Acesso (RBAC)

O sistema substitui o modelo simplificado anterior por um ecossistema **RBAC (*Role-Based Access Control*) com 5 níveis hierárquicos bem delimitados**:

### 3.1. Níveis Hierárquicos de Acesso
| Perfil | Nível | Escopo | Responsabilidades e Privilégios |
| :--- | :---: | :--- | :--- |
| **`SUPER_ADMIN`** | Nível 1 | Global (Plataforma) | Acesso irrestrito a todas as empresas; cadastro e bloqueio de novas empresas contratantes; auditoria global. |
| **`ADMIN_EMPRESA`** | Nível 2 | Empresa Específica | Gestor executivo da empresa contratante; cadastra usuários internos, clientes da empresa, define perfis e **cria tabelas/campos personalizados**. |
| **`SUPERVISOR`** | Nível 3 | Departamental | Distribui ordens de serviço, aprova orçamentos, monitora indicadores (KPIs), reatribui técnicos e encerra chamados. |
| **`TECNICO`** | Nível 4 | Operacional de Campo | Visualiza suas ordens atribuídas, aceita atendimento, registra apontamentos de tempo, atualiza status e adiciona peças/itens. |
| **`CLIENTE_SOLICITANTE`**| Nível 5 | Portal do Cliente | Acesso restrito ao portal de autoatendimento da empresa para abertura de novas demandas e acompanhamento do status de suas ordens. |

### 3.2. Matriz de Permissões Granulares
As operações do sistema vinculam-se a privilégios atômicos:
* `EMPRESA_GERENCIAR`, `EMPRESA_CONFIGURAR`
* `USUARIO_CRIAR`, `USUARIO_EDITAR`, `USUARIO_INATIVAR`
* `ORDEM_CRIAR`, `ORDEM_ATRIBUIR`, `ORDEM_ATUALIZAR_STATUS`, `ORDEM_CANCELAR`, `ORDEM_VISUALIZAR_TODAS`, `ORDEM_VISUALIZAR_PROPRIAS`
* `CAMPO_CUSTOMIZADO_CRIAR`, `CAMPO_CUSTOMIZADO_GERENCIAR`
* `RELATORIO_EXPORTAR`, `AUDITORIA_CONSULTAR`

---

## 4. Mecanismo de Extensibilidade e Tabelas/Campos Personalizados

Para permitir que cada empresa adapte o SGOS às suas peculiaridades sem quebrar a padronização do sistema:

### 4.1. Arquitetura de Customização de Atributos
O administrador da empresa pode associar **campos adicionais** às entidades centrais (`ORDEM_SERVICO`, `CLIENTE`, `DISPOSITIVO/EQUIPAMENTO`).

* **Tipos de Campos Suportados:**
  * `TEXTO` (VARCHAR / TEXT): ex: "Número de Série", "Modelo da Placa".
  * `NUMERICO` (DECIMAL / INT): ex: "Tensão de Entrada (V)", "Horímetro", "Metragem".
  * `DATA` (DATE / DATETIME): ex: "Data de Validade da Garantia".
  * `BOOLEANO` (TINYINT): ex: "Equipamento em Garantia? (Sim/Não)".
  * `SELECAO` (ENUM / LISTA): ex: Opções predefinidas em lista separada por vírgulas.
* **Regras de Validação:**
  * Obrigatoriedade (`obrigatorio = TRUE/FALSE`).
  * Ordem de exibição na interface (`ordem_exibicao`).
  * Rótulo de exibição (`label`) e chave de identificação (`slug`).

---

## 5. Dicionário de Dados Expandido (Fase 2)

### 5.1. Novas Tabelas e Estruturas

#### Tabela: `empresas`
Entidade primária do ecossistema Multi-Tenant.
* `id` **INT AUTO_INCREMENT PRIMARY KEY**: Identificador único da organização.
* `cnpj` **VARCHAR(18) NOT NULL UNIQUE**: Cadastro Nacional da Pessoa Jurídica.
* `razao_social` **VARCHAR(150) NOT NULL**: Razão social formal.
* `nome_fantasia` **VARCHAR(100) NOT NULL**: Nome comercial da empresa.
* `email_contato` **VARCHAR(100) NOT NULL**: E-mail institucional de contato.
* `telefone` **VARCHAR(20)**: Telefone corporativo.
* `status` **ENUM('ATIVO', 'BLOQUEADO', 'TESTE') NOT NULL DEFAULT 'ATIVO'**: Situação cadastral.
* `criado_em` **DATETIME DEFAULT CURRENT_TIMESTAMP**: Registro temporal de entrada.

#### Tabela: `perfis` e `permissoes`
Substitui o enum estático por controle RBAC dinâmico.
* `perfis`: `id`, `nome` (SUPER_ADMIN, ADMIN_EMPRESA, SUPERVISOR, TECNICO, CLIENTE), `descricao`, `empresa_id` (NULL para perfis de sistema).
* `permissoes`: `id`, `nome_chave` (ex: `ORDEM_CRIAR`), `descricao`, `modulo`.
* `perfil_permissoes`: Tabela associativa relacionando `perfil_id` e `permissao_id`.

#### Tabela: `usuarios` (Atualizada para Fase 2)
* `id` **INT AUTO_INCREMENT PRIMARY KEY**.
* `empresa_id` **INT NOT NULL**: FK para `empresas(id)` ON DELETE RESTRICT ON UPDATE CASCADE.
* `nome` **VARCHAR(100) NOT NULL**.
* `email` **VARCHAR(100) NOT NULL UNIQUE**.
* `senha_hash` **VARCHAR(255) NOT NULL**: Hash BCrypt.
* `perfil_id` **INT NOT NULL**: FK para `perfis(id)`.
* `status` **ENUM('ATIVO', 'INATIVO') DEFAULT 'ATIVO'**.
* `criado_em` **DATETIME DEFAULT CURRENT_TIMESTAMP**.

#### Tabela: `ordens_servico` (Atualizada para Fase 2)
* `id` **INT AUTO_INCREMENT PRIMARY KEY**.
* `empresa_id` **INT NOT NULL**: FK para `empresas(id)` (Isolamento Multi-Tenant).
* `codigo_sequencial` **INT NOT NULL**: Número da OS sequencial por empresa (ex: OS #001 da Empresa A).
* `descricao` **TEXT NOT NULL**.
* `prioridade` **ENUM('BAIXA', 'MEDIA', 'ALTA', 'URGENTE') NOT NULL DEFAULT 'MEDIA'**: Nível de criticidade.
* `status` **ENUM('ABERTA', 'EM_ANDAMENTO', 'AGUARDANDO_PECA', 'CONCLUIDA', 'CANCELADA') NOT NULL DEFAULT 'ABERTA'**.
* `cliente_id` **INT NOT NULL**: FK para `clientes(id)`.
* `tecnico_id` **INT NOT NULL**: FK para `usuarios(id)`.
* `criador_id` **INT NOT NULL**: FK para `usuarios(id)` (rastreabilidade de quem abriu).
* `previsao_conclusao` **DATETIME NULL**: Meta de SLA de atendimento.
* `data_abertura` **DATETIME DEFAULT CURRENT_TIMESTAMP**.
* `data_fechamento` **DATETIME NULL**: Registro de encerramento do chamado.

#### Tabela: `historico_ordens` (Auditoria Completa)
Rastreia 100% das alterações para conformidade e prestação de contas.
* `id` **INT AUTO_INCREMENT PRIMARY KEY**.
* `ordem_id` **INT NOT NULL**: FK para `ordens_servico(id)` ON DELETE CASCADE.
* `usuario_id` **INT NOT NULL**: FK para `usuarios(id)`.
* `status_anterior` **VARCHAR(30)**.
* `status_novo` **VARCHAR(30) NOT NULL**.
* `observacao` **TEXT**: Justificativa ou apontamento técnico.
* `criado_em` **DATETIME DEFAULT CURRENT_TIMESTAMP**.

#### Tabela: `campos_personalizados` (Definição de Atributos por Empresa)
* `id` **INT AUTO_INCREMENT PRIMARY KEY**.
* `empresa_id` **INT NOT NULL**: FK para `empresas(id)`.
* `entidade_alvo` **ENUM('ORDEM_SERVICO', 'CLIENTE') NOT NULL**: Entidade que recebe o campo.
* `nome_campo` **VARCHAR(50) NOT NULL**: Identificador legível (ex: "Número de Série").
* `chave_identificador` **VARCHAR(50) NOT NULL**: Slug interno (ex: "numero_serie").
* `tipo_dado` **ENUM('TEXTO', 'NUMERO', 'DATA', 'BOOLEANO', 'SELECAO') NOT NULL**.
* `opcoes_selecao` **TEXT NULL**: Itens separados por vírgula para tipo SELECAO.
* `obrigatorio` **BOOLEAN NOT NULL DEFAULT FALSE**.
* `ordem_exibicao` **INT DEFAULT 0**.

#### Tabela: `valores_campos_personalizados` (Armazenamento dos Valores Customizados)
* `id` **INT AUTO_INCREMENT PRIMARY KEY**.
* `campo_id` **INT NOT NULL**: FK para `campos_personalizados(id)` ON DELETE CASCADE.
* `registro_id` **INT NOT NULL**: ID da entidade alvo (ex: ID da Ordem de Serviço).
* `valor_texto` **TEXT NULL**: Armazena o valor correspondente.
* `criado_em` **DATETIME DEFAULT CURRENT_TIMESTAMP**.
* `atualizado_em` **DATETIME ON UPDATE CURRENT_TIMESTAMP**.

---

## 6. Segurança e Autenticação Corporativa (JWT)

1. **Protocolo:** Autenticação *Stateless* via **JSON Web Tokens (JWT)** com padrão RFC 7519.
2. **Claims do Token:** O token conteria:
   * `sub` (ID do usuário)
   * `empresa_id` (Tenant de ancoragem)
   * `roles` (Perfis e privilégios RBAC)
   * `exp` (Prazo de expiração)
3. **Criptografia de Credenciais:** `BCryptPasswordEncoder` com custo de iteração 12.
4. **Filtro de Segurança Spring Security:** Intercepta cada requisição HTTP, extrai o `empresa_id` e injeta no `SecurityContextHolder`, garantindo que nenhuma consulta acesse registros de tenants alheios.

---

## 7. Mapeamento de Endpoints Expandidos (Fase 2)

| Método | Endpoint | Papel Mínimo | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Público | Autenticação de credenciais e emissão de JWT. |
| `GET` | `/api/empresas` | `SUPER_ADMIN` | Listagem de empresas clientes da plataforma. |
| `POST` | `/api/empresas` | `SUPER_ADMIN` | Cadastro de nova empresa contratante. |
| `GET` | `/api/usuarios` | `ADMIN_EMPRESA` | Lista os operadores e técnicos da empresa atual. |
| `POST` | `/api/usuarios` | `ADMIN_EMPRESA` | Cadastra novo técnico ou operador com perfil específico. |
| `GET` | `/api/campos-customizados` | `ADMIN_EMPRESA` | Lista campos personalizados da empresa. |
| `POST` | `/api/campos-customizados` | `ADMIN_EMPRESA` | Cria novo campo personalizado para OS ou Clientes. |
| `GET` | `/api/ordens/{id}/historico` | `TECNICO` | Consulta a linha do tempo e auditoria da ordem. |
| `POST` | `/api/ordens/{id}/apontamento`| `TECNICO` | Registra nota técnica ou transição de status no histórico. |
