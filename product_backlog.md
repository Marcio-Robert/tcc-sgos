# PRODUCT BACKLOG & SPRINT PLANNING (MVP - SGOS)

Este documento centraliza todas as tarefas necessárias para o desenvolvimento do Sistema de Gestão de Ordens de Serviço (SGOS), organizadas através da metodologia ágil Scrum, divididas em Sprints de entrega funcional.

---

## SPRINT 1: Fundação de Dados (Banco de Dados)
**Objetivo da Sprint:** Estabelecer a camada de persistência e garantir que as tabelas estejam prontas para receber dados estruturados.

- [ ] **Task 1.1:** Desenvolver o script de criação do banco (`schema.sql`) com as tabelas `usuarios`, `clientes` e `ordens_servico`, garantindo as chaves estrangeiras.
- [ ] **Task 1.2:** Executar o script no MySQL local (XAMPP/nativo).
- [ ] **Task 1.3:** Inserir registros de teste (*seed data*) nas tabelas para facilitar a validação da API no futuro.
- [ ] **Task 1.4:** Extrair o diagrama Entidade-Relacionamento (DER) para anexar como **Figura 1** no artigo do TCC.

---

## SPRINT 2: Backend Core (Estrutura Java e JPA)
**Objetivo da Sprint:** Levantar o servidor Spring Boot e estabelecer o mapeamento objeto-relacional (ORM) com o banco de dados.

- [ ] **Task 2.1:** Gerar a estrutura inicial do projeto Spring Boot (dependências: Web, JPA, MySQL Driver, Lombok).
- [ ] **Task 2.2:** Configurar o arquivo `application.properties` com as credenciais do banco de dados local.
- [ ] **Task 2.3:** Criar o pacote `models` e as classes Java (`Usuario`, `Cliente`, `OrdemServico`) utilizando as anotações mapeadoras do JPA (`@Entity`).
- [ ] **Task 2.4:** Criar o pacote `repositories` e as interfaces estendendo `JpaRepository` para viabilizar operações CRUD sem SQL manual.

---

## SPRINT 3: Backend Lógica (Regras e Endpoints REST)
**Objetivo da Sprint:** Expor as rotas HTTP para que o mundo externo (e nosso PHP) consiga interagir com o sistema trafegando JSON.

- [ ] **Task 3.1:** Criar o pacote `services` e implementar a lógica de negócio (validar status, buscar dados agregados).
- [ ] **Task 3.2:** Criar o pacote `controllers` e mapear o endpoint de leitura (`GET /api/ordens`).
- [ ] **Task 3.3:** Mapear o endpoint de criação de chamados (`POST /api/ordens`).
- [ ] **Task 3.4:** Mapear o endpoint de transição de status (`PUT /api/ordens/{id}/status`).
- [ ] **Task 3.5:** Executar requisições de teste simuladas no Postman e extrair os *prints* do código Java e da resposta 200 OK para as **Figuras 2 e 4** do TCC.

---

## SPRINT 4: Frontend (Consumo PHP e UI/UX)
**Objetivo da Sprint:** Construir a interface do usuário responsiva e dinâmica, que consumirá ativamente a API construída nas sprints anteriores.

- [ ] **Task 4.1:** Criar a base visual HTML5 e as folhas de estilo `style.css` (Design moderno, limpo, uso de Glassmorphism e CSS Vanilla).
- [ ] **Task 4.2:** Implementar a lógica PHP (`index.php`) para disparar uma requisição cURL de leitura para a API, fazer o *parsing* do JSON e renderizar a tabela do Dashboard.
- [ ] **Task 4.3:** Construir o formulário de "Abertura de OS" e codificar a submissão via POST encapsulando os dados em JSON para a API Java.
- [ ] **Task 4.4:** Validar todo o fluxo pelo navegador (End-to-End) e capturar a tela final renderizada para a **Figura 3** do TCC.
