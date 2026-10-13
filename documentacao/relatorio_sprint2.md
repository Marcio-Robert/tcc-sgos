# RELATÓRIO DE EXECUÇÃO: SPRINT 2
## Backend Core (Estrutura Java, Spring Boot 3 & JPA)

* **Projeto:** SGOS - Sistema de Gestão de Ordens de Serviço
* **Metodologia:** Scrum / Iterativo-Incremental
* **Fase:** Sprint 2 de 4
* **Data de Execução:** 12 de Outubro de 2026
* **Status Geral da Sprint:** **100% Concluída (Camada de Domínio e ORM Operante)**

---

## 1. Resumo Executivo da Sprint 2

A Sprint 2 concretizou a camada de domínio e o núcleo do Backend da aplicação. Foi estruturado o projeto **Java 17 / Spring Boot 3.3.4** no diretório `sgos-api/`, construído o mapeamento objeto-relacional (ORM) com Jakarta Persistence e Hibernate, configurado o pool de conexões **HikariCP** apontando para o MySQL local e validadas todas as transações de leitura de entidades através de testes automatizados de integração.

---

## 2. Operações Técnicas Realizadas Automaticamente

### 2.1. Criação e Estruturação do Projeto (`sgos-api/`)
* Gerada a base do projeto Spring Boot 3.3.4 com Maven Wrapper (`mvnw.cmd`).
* **Dependências integradas no `pom.xml`:**
  * `spring-boot-starter-web`: Camada MVC RESTful.
  * `spring-boot-starter-data-jpa`: Abstração de persistência relacional com Hibernate 6.
  * `mysql-connector-j`: Driver JDBC nativo para conexão com MySQL 8.x / MariaDB.
  * `lombok`: Suporte a redução de código boilerplate.
  * `spring-boot-starter-test`: Framework de testes com JUnit 5 e AssertJ.

### 2.2. Configuração de Conexão e Pool HikariCP (`application.properties`)
* Configurada a URL JDBC: `jdbc:mysql://127.0.0.1:3306/sgos_db?serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8`.
* Pool de alta performance **HikariCP** configurado (`SgosHikariPool`) com 10 conexões máximas e timeout de 30 segundos.
* Modo DDL do Hibernate definido como `update` com `open-in-view=false` para otimização de transações.

### 2.3. Mapeamento Objeto-Relacional (Entidades de Domínio)
Foram modeladas e compiladas as entidades no pacote `com.tcc.sgos.models`:
1. `PerfilUsuario`: Enumeração (`GESTOR`, `TECNICO`).
2. `StatusOrdem`: Enumeração (`ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`).
3. `Usuario`: Entidade mapeando `usuarios`, com chave primária auto-incremental, e-mail único e controle de carimbo temporal (`criadoEm`).
4. `Cliente`: Entidade mapeando `clientes` com dados cadastrais e de contato.
5. `OrdemServico`: Entidade central com anotações `@ManyToOne(fetch = FetchType.EAGER)` mapeando os relacionamentos com `Cliente` e `Usuario` (Técnico), com validação de status e carimbo de `dataAbertura`.

### 2.4. Criação dos Repositórios Spring Data JPA
No pacote `com.tcc.sgos.repositories`, foram criadas as interfaces que estendem `JpaRepository`:
* `UsuarioRepository`: Métodos de consulta derivados `findByEmail` e `findByPerfil`.
* `ClienteRepository`: Consulta com busca parcial `findByNomeContainingIgnoreCase`.
* `OrdemServicoRepository`: Consultas especializadas `findByStatus`, `findByClienteId`, `findByTecnicoId` e ordenação temporal `findAllByOrderByDataAberturaDesc`.

---

## 3. Resultados dos Testes Automatizados (CT-05 a CT-07)

Executados testes reais de carregamento de contexto e recuperação de dados contra o banco MySQL via `mvnw test`:

| Caso de Teste | Alvo / Escopo | Procedimento Executado | Resultado Obtido | Veredito |
| :---: | :--- | :--- | :--- | :---: |
| **CT-05** | **Bootstrapping do Spring Boot** | Execução de `SgosApiApplicationTests#contextLoads`. | Boot em 4.23 segundos com detecção dos 3 repositórios JPA. | **PASS** |
| **CT-06** | **Pool de Conexões HikariCP** | Handshake JDBC automático na inicialização. | Pool `SgosHikariPool` inicializado e conectado à porta 3306 sem falhas. | **PASS** |
| **CT-07** | **Mapeamento JPA e Consultas** | Execução de queries automáticas pelo Hibernate contra a massa de dados da Sprint 1. | Contagem de 3 usuários, 3 clientes e 5 ordens confirmadas; navegação dos relacionamentos de OS com Cliente e Técnico validada. | **PASS** |

---

## 4. Verificação do Definition of Done (DoD) da Sprint 2

- [x] Aplicação Spring Boot compila e sobe na porta 8080 (`BUILD SUCCESS`).
- [x] Conexão com o banco de dados `sgos_db` estabelecida com sucesso pelo pool HikariCP.
- [x] Entidades JPA mapeiam fielmente as tabelas do MySQL sem incompatibilidade de tipos.
- [x] Repositórios criados e testados com queries de leitura e relacionamentos.
- [x] Casos de teste CT-05, CT-06 e CT-07 homologados com **100% PASS**.

---

## 5. Parecer para Início da Sprint 3

Com a fundação de domínio e acesso a dados plenamente operantes, a arquitetura está 100% pronta para a **Sprint 3: Backend Lógica & Endpoints RESTful**, onde serão implementados os controladores REST (`@RestController`), as regras de transição de status (`@Service`), a configuração global de CORS e as chamadas via Postman para captura das **Figuras 2 e 4** do artigo de TCC.
