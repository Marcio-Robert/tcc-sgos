# PRODUCT BACKLOG - FASE 2: APRIMORAMENTO EMPRESARIAL & ESCALA (SGOS ENTERPRISE)
## Metodologia Ágil Scrum • Iterativo e Incremental • Arquitetura Multi-Tenant & RBAC

---

## Visão Geral das Sprints da Fase 2

| Sprint | Foco Temático | Principais Entregáveis | Status |
| :---: | :--- | :--- | :---: |
| **SPRINT 5** | **Fundação Multi-Tenant & RBAC** | Schema de Banco de Dados com Empresas, Perfis, Permissões e Entidades JPA. | *Planejada* |
| **SPRINT 6** | **Segurança JWT & Isolamento de Tenant** | Autenticação Stateless JWT e injeção automática de contexto de empresa na API. | *Planejada* |
| **SPRINT 7** | **Motor de Extensibilidade Dinâmica** | Mecanismo de criação de campos/tabelas personalizadas por empresa sem alterar DDL. | *Planejada* |
| **SPRINT 8** | **Auditoria, Linha do Tempo & SLA** | Histórico automático de eventos de OS, cálculo de prazos e priorização crítica. | *Planejada* |
| **SPRINT 9** | **Frontend Corporativo & Backstage** | Interface PHP com login JWT, gestão de campos dinâmicos e controle por perfil. | *Planejada* |

---

### SPRINT 5: Fundação Multi-Tenant, Empresas & Modelo RBAC
**Meta da Sprint:** Adaptar a base de dados relacional e a camada de domínio Java para acomodar a hierarquia de empresas contratantes (*tenants*), perfis RBAC granulares e relacionamento de chaves estrangeiras com integridade estrita.

* [ ] **Task 5.1:** Criar script SQL de migração `database/fase2_schema_multitenant.sql` contendo:
  - Criação da tabela `empresas` (CNPJ, Razão Social, Nome Fantasia, Status).
  - Criação das tabelas de RBAC: `perfis`, `permissoes` e `perfil_permissoes`.
  - Atualização das tabelas existentes (`usuarios`, `clientes`, `ordens_servico`) adicionando `empresa_id` com restrição de chave estrangeira.
  - Criação das tabelas de extensibilidade e auditoria: `campos_personalizados`, `valores_campos_personalizados` e `historico_ordens`.
* [ ] **Task 5.2:** Inserir dados sementes (*seed data*) representando duas empresas distintas (ex: Empresa 1 de Serviços de TI e Empresa 2 de Engenharia Térmica/Climatização) e perfis padrão (`SUPER_ADMIN`, `ADMIN_EMPRESA`, `SUPERVISOR`, `TECNICO`, `CLIENTE`).
* [ ] **Task 5.3:** Modelar as novas entidades JPA no pacote `com.tcc.sgos.models`:
  - `Empresa.java`, `Perfil.java`, `Permissao.java`, `HistoricoOrdem.java`, `CampoPersonalizado.java`, `ValorCampoPersonalizado.java`.
* [ ] **Task 5.4:** Atualizar as entidades existentes (`Usuario`, `Cliente`, `OrdemServico`) com o mapeamento `@ManyToOne` para `Empresa` e os novos atributos (prioridade, SLA, sequencial).
* [ ] **Task 5.5:** Criar os repositórios Spring Data JPA com métodos derivados por tenant (ex: `findByEmpresaId`, `findByEmpresaIdAndStatus`).

**Critérios de Aceite (Definition of Done - DoD):**
- [ ] Script de migração executa no MySQL sem erros de sintaxe ou violações de integridade referencial.
- [ ] Entidades e repositórios compilam perfeitamente na API Java Spring Boot (`BUILD SUCCESS`).
- [ ] Testes de unidade e persistência validam que registros de empresas distintas são salvos e identificados com precisão.

---

### SPRINT 6: Autenticação Segura JWT & Contexto de Tenant no Backend
**Meta da Sprint:** Implementar a segurança corporativa stateless com Spring Security e JSON Web Tokens (JWT), garantindo que cada requisição carregue o identificador da empresa e impeça qualquer acesso cruzado indevido.

* [ ] **Task 6.1:** Integrar as dependências `spring-boot-starter-security` e `java-jwt` (ou `jjwt`) no `pom.xml`.
* [ ] **Task 6.2:** Criar utilitário `JwtTokenProvider` para geração, validação e extração de *claims* (`usuarioId`, `empresaId`, `roles`, `email`).
* [ ] **Task 6.3:** Implementar o endpoint de autenticação `POST /api/auth/login` recebendo e-mail e senha, validando com `BCryptPasswordEncoder` e retornando token JWT e dados do perfil.
* [ ] **Task 6.4:** Desenvolver filtro de segurança `JwtAuthenticationFilter` interceptando as requisições, validando o token no header `Authorization: Bearer <token>` e registrando o contexto de segurança.
* [ ] **Task 6.5:** Criar serviço de contexto de tenant (`TenantContextService`) para disponibilizar o `empresaId` autenticado de forma transparente para toda a camada de serviços da API.
* [ ] **Task 6.6:** Adaptar os serviços existentes para que todas as listagens e criações utilizem estritamente o `empresaId` do token autenticado.

**Critérios de Aceite (Definition of Done - DoD):**
- [ ] Tentativa de acesso sem token ou com token expirado retorna status HTTP `401 Unauthorized`.
- [ ] Usuário logado na Empresa 1 só consegue listar ordens e clientes pertencentes à Empresa 1 (isolamento 100% comprovado).
- [ ] Senhas de usuários armazenadas no banco exclusivamente sob formato hash criptografado (BCrypt).

---

### SPRINT 7: Motor de Customização Dinâmica & Extensibilidade por Empresa
**Meta da Sprint:** Capacitar os administradores de cada empresa a definir atributos e campos adicionais para as ordens de serviço e clientes, viabilizando o atendimento a qualquer nicho de mercado sem alteração de código.

* [ ] **Task 7.1:** Implementar DTOs para definição de campos personalizados: `CampoPersonalizadoRequestDTO` (nome, tipo, obrigatório, opções).
* [ ] **Task 7.2:** Criar controlador `CampoPersonalizadoController` expondo endpoints para gestão de atributos:
  - `GET /api/campos-personalizados`: Lista campos da empresa autenticada por entidade alvo.
  - `POST /api/campos-personalizados`: Criação de novo atributo para a empresa (restrito a `ADMIN_EMPRESA`).
  - `DELETE /api/campos-personalizados/{id}`: Inativação de campo personalizado.
* [ ] **Task 7.3:** Desenvolver serviço de validação dinâmica (`CustomFieldValidationService`):
  - Validar se campos obrigatórios foram preenchidos.
  - Validar compatibilidade de tipos (se numérico, se data válida, se opção presente na lista).
* [ ] **Task 7.4:** Atualizar o endpoint `POST /api/ordens` e `PUT /api/ordens/{id}` para receber e persistir um mapa de atributos personalizados (`valoresCustomizados`) associados à ordem.
* [ ] **Task 7.5:** Atualizar retorno de detalhe de ordem (`GET /api/ordens/{id}`) para incluir os campos dinâmicos e seus respectivos valores preenchidos.

**Critérios de Aceite (Definition of Done - DoD):**
- [ ] Administrador da Empresa de TI consegue criar o campo "Patrimônio/Número de Série" e o Administrador de Climatização cria "Capacidade em BTUs".
- [ ] Envio de valor incompatível (ex: texto em campo definido como numérico) retorna HTTP `400 Bad Request` com mensagem clara.
- [ ] Consulta da ordem retorna tanto os campos padrões quanto os campos personalizados preenchidos.

---

### SPRINT 8: Auditoria Avançada, Linha do Tempo & Gestão de SLA / Prioridade
**Meta da Sprint:** Construir a esteira de auditoria de eventos e gestão de prazos, gravando todo o histórico de mudanças de status com justificativas e cálculo de prioridades.

* [ ] **Task 8.1:** Criar ouvinte de eventos de domínio JPA (`EntityListener` ou `@PreUpdate`) para disparar a gravação no `HistoricoOrdem` sempre que uma ordem for criada ou mudar de status.
* [ ] **Task 8.2:** Implementar endpoint `GET /api/ordens/{id}/historico` retornando a linha do tempo completa da OS (data/hora, autor da mudança, status anterior, novo status e observações técnicas).
* [ ] **Task 8.3:** Implementar regras de priorização (`BAIXA`, `MEDIA`, `ALTA`, `URGENTE`) com cálculo estimado de data limite de atendimento com base no SLA da empresa.
* [ ] **Task 8.4:** Criar endpoint `POST /api/ordens/{id}/apontamento` permitindo ao técnico registrar notas e pareceres intermediários sem necessariamente alterar o status.

**Critérios de Aceite (Definition of Done - DoD):**
- [ ] Toda transição de status gera registro imutável na tabela de auditoria com carimbo de data/hora e autor.
- [ ] Linha do tempo da OS recuperada via REST em ordem cronológica de acontecimentos.
- [ ] Filtro de listagem de ordens permite ordenar por criticidade de prioridade e proximidade do prazo de SLA.

---

### SPRINT 9: Frontend Web Corporativo (Painel Multi-Tenant, RBAC & Customização em PHP)
**Meta da Sprint:** Atualizar a interface do consumidor em PHP para suportar autenticação com JWT, tela de login, alternância contextual por perfil de usuário e tela administrativa para criação de campos customizados.

* [ ] **Task 9.1:** Desenvolver tela de login corporativo (`login.php`) enviando credenciais para `/api/auth/login` e armazenando o token JWT e dados do perfil na sessão PHP de forma segura.
* [ ] **Task 9.2:** Atualizar `api_client.php` para injetar automaticamente o cabeçalho `Authorization: Bearer <token>` em todas as requisições de cURL.
* [ ] **Task 9.3:** Construir módulo de gestão administrativa (`configuracoes.php` ou modal de configurações da empresa) permitindo aos administradores cadastrar e visualizar campos personalizados.
* [ ] **Task 9.4:** Atualizar o modal e formulário de "Nova OS" para renderizar dinamicamente os inputs de acordo com os campos personalizados cadastrados na empresa do usuário conectado.
* [ ] **Task 9.5:** Adaptar o Dashboard (`index.php`) com controle visual de privilégios (ex: botão de cancelar apenas para administradores/supervisores; aba de configurações oculta para técnicos).
* [ ] **Task 9.6:** Implementar aba de Linha do Tempo / Histórico na visualização de detalhes da OS.

**Critérios de Aceite (Definition of Done - DoD):**
- [ ] Usuário não autenticado é redirecionado automaticamente para a tela de login.
- [ ] Campos personalizados criados no painel administrativo aparecem automaticamente no formulário de abertura de chamado.
- [ ] Interface ajusta botões e menus de acordo com o papel RBAC do usuário conectado.
- [ ] 100% da comunicação preserva o desacoplamento via cURL/JSON sem acesso direto ao banco.
