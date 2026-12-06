<p align="center">
  <img src="documentacao/assets/logo-sgos.png" alt="Logo SGOS" width="380" />
</p>

# SGOS — Sistema de Gestão de Ordens de Serviço

[![Java](https://img.shields.io/badge/Java-17-orange.svg?style=flat-square&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![PHP](https://img.shields.io/badge/PHP-8.2-blue.svg?style=flat-square&logo=php)](https://www.php.net/)
[![MySQL / TiDB](https://img.shields.io/badge/MySQL-InnoDB%20%7C%20TiDB%20Cloud-4479A1.svg?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![Automated Tests](https://img.shields.io/badge/JUnit%20%26%20MockMvc-14%20Passing-success.svg?style=flat-square)](https://github.com/Marcio-Robert/tcc-sgos)
[![Integration Cases](https://img.shields.io/badge/CT--01%20a%20CT--16-100%25%20Aprovado%20(24%20ms)-success.svg?style=flat-square)](documentacao/Artigo_TCC2_SGOS_MarcioRobert.pdf)
[![Render Deploy](https://img.shields.io/badge/Cloud-Render%20%2B%20TiDB-46E3B7.svg?style=flat-square&logo=render)](https://sgos-web-mwkq.onrender.com/)

O **SGOS (Sistema de Gestão de Ordens de Serviço)** é uma aplicação web distribuída desenvolvida como Trabalho de Conclusão de Curso (TCC II) na **Universidade Estadual do Piauí (UESPI — CTU)** e apresentada no **I ENCCTU (1º Encontro Científico do CTU-UESPI)**.

O projeto substitui controles manuais e planilhas isoladas por uma plataforma web centralizada, baseada em uma **arquitetura cliente-servidor desacoplada** que integra um backend transacional em **Java 17 (Spring Boot 3)** e um frontend responsivo em **PHP 8.2 + Vanilla CSS/JS**, comunicando-se exclusivamente via **API RESTful JSON (Richardson Nível 2)**.

---

## 🌐 Demonstração Online e Documentos Oficiais

| Recurso | Link / Arquivo | Observações |
| :--- | :--- | :--- |
| **Aplicação Web (PC & Celular)** | [**sgos-web-mwkq.onrender.com**](https://sgos-web-mwkq.onrender.com/) | Interface Light Clean Corporativo responsiva |
| **API RESTful (Backend Java)** | [**sgos-api.onrender.com**](https://sgos-api.onrender.com/) | Endpoints: `/api/ordens`, `/api/clientes`, `/api/usuarios` |
| **Artigo Científico (TCC II)** | [**Artigo_TCC2_SGOS_MarcioRobert.pdf**](documentacao/Artigo_TCC2_SGOS_MarcioRobert.pdf) | Texto completo formatado com modelagem, código e resultados |
| **Banner Oficial (I ENCCTU)** | [**Banner_I_ENCCTU_SGOS.pdf**](documentacao/Banner_I_ENCCTU_SGOS.pdf) | Pôster apresentado na exposição científica |

> [!NOTE]
> Os serviços online operam no **plano gratuito do Render** acoplados a um cluster **TiDB Cloud Starter** (compatível com MySQL 8). Após **15 minutos de inatividade**, o Render coloca os containers em repouso e o primeiro acesso pode levar cerca de **30 a 50 segundos** para reativar os serviços; em seguida a navegação responde normalmente com persistência real em nuvem.

---

## 🎯 1. Sobre o Projeto e Problema Resolvido

Em micro e pequenas empresas de assistência técnica e serviços de TI, o uso de fichas de papel ou planilhas desconectadas gera perda de históricos, atrasos no atendimento, retrabalho e ausência de rastreabilidade sobre quem atendeu cada chamado e em que etapa o serviço se encontra.

O **SGOS** resolve esse gargalo oferecendo:
- **Gestão centralizada** de **clientes demandantes**, **técnicos/gestores** e **ordens de serviço**;
- **Painel gerencial em tempo real** com 5 indicadores clicáveis (Total, Abertas, Em Andamento, Concluídas e Canceladas), filtros por status, busca instantânea e telemetria de latência da API;
- **Acesso multiplataforma imediato** pelo navegador no computador ou smartphone (layout adaptativo em cartões para telas móveis).

---

## 🏛️ 2. Arquitetura Desacoplada

O núcleo técnico do projeto é a **segregação estrita de responsabilidades** entre ecossistemas heterogêneos:

- **Zero SQL no Frontend (`sgos-web`)**: o código PHP não possui drivers `PDO` ou `MySQLi` e não executa consultas SQL diretas. Toda operação é realizada exclusivamente via requisições HTTP REST (`cURL`) com payloads JSON (`RFC 8259`).
- **Backend RESTful Nível 2 de Richardson (`sgos-api`)**: recursos endereçáveis por URIs uniformes (`/api/ordens`, `/api/clientes`, `/api/usuarios`), uso semântico dos verbos HTTP (`GET`, `POST`, `PUT`, `DELETE`) e códigos de status padronizados (`200`, `201`, `204`, `400`, `404`, `409`, `500`).
- **Persistência Relacional e Pool de Conexões**: Spring Data JPA / Hibernate com carregamento preguiçoso otimizado via `@ManyToOne(fetch = FetchType.LAZY)` e `@EntityGraph`, aliado ao pool **HikariCP (`SgosHikariPool`)** e motor **MySQL InnoDB (ACID)**.

```mermaid
flowchart LR
    subgraph Cliente ["Camada de Apresentação"]
        BrowserDesktop["Navegador Desktop\n(1440×900)"]
        BrowserMobile["Navegador Mobile\n(Smartphone / 390×844)"]
    end

    subgraph Frontend ["Frontend Web (PHP 8.2)"]
        WebServer["Apache / PHP Built-in\n(Porta 8000 / $PORT)"]
        PHPClient["api_client.php\n(cURL HTTP/REST • Zero SQL)"]
        UI["Vanilla CSS & JS\n(Light Clean Corporativo + PRG)"]
    end

    subgraph Backend ["Backend API (Java 17 + Spring Boot 3.3.4)"]
        SpringAPI["sgos-api\n(Porta 8080 / $PORT)"]
        Controllers["Controllers REST + GlobalExceptionHandler\n(Richardson Nível 2 • DTOs • Bean Validation)"]
        Domain["Serviços & Domínio\n(Máquina de Estados da OS)"]
        JPA["Spring Data JPA / Hibernate\n(FetchType.LAZY + EntityGraphs + HikariCP)"]
    end

    subgraph Banco ["Persistência de Dados"]
        MySQL[("MySQL 8 / MariaDB / TiDB Cloud\nInnoDB • ACID • utf8mb4\nsgos_db")]
    end

    BrowserDesktop --> WebServer
    BrowserMobile --> WebServer
    WebServer --> UI
    WebServer --> PHPClient
    PHPClient -- "JSON sobre HTTPS/HTTP" --> SpringAPI
    SpringAPI --> Controllers
    Controllers --> Domain
    Domain --> JPA
    JPA -- "JDBC + TLS/TCP" --> MySQL
```

---

## 📊 3. Modelo Entidade-Relacionamento (DER)

O esquema relacional em [schema.sql](database/schema.sql) foi modelado na 3ª Forma Normal com integridade referencial física (`ON DELETE RESTRICT ON UPDATE CASCADE`) e codificação `utf8mb4_unicode_ci`:

```mermaid
erDiagram
    USUARIOS ||--o{ ORDENS_SERVICO : "atende (1:N)"
    CLIENTES ||--o{ ORDENS_SERVICO : "solicita (1:N)"

    USUARIOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_120 nome "NOT NULL"
        VARCHAR_120 email "NOT NULL, UNIQUE"
        VARCHAR_255 senha "NOT NULL (@JsonIgnore)"
        ENUM perfil "'GESTOR', 'TECNICO' NOT NULL"
        DATETIME criado_em "DEFAULT CURRENT_TIMESTAMP"
    }

    CLIENTES {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_120 nome "NOT NULL"
        VARCHAR_20 telefone "NULL"
        VARCHAR_255 endereco "NULL"
        DATETIME criado_em "DEFAULT CURRENT_TIMESTAMP"
    }

    ORDENS_SERVICO {
        BIGINT id PK "AUTO_INCREMENT"
        TEXT descricao "NOT NULL"
        DATETIME data_abertura "NOT NULL, DEFAULT CURRENT_TIMESTAMP"
        ENUM status "'ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA' NOT NULL"
        BIGINT cliente_id FK "NOT NULL (ON DELETE RESTRICT)"
        BIGINT tecnico_id FK "NOT NULL (ON DELETE RESTRICT)"
    }
```

<details>
<summary>Visualizar figura oficial do DER presente no artigo</summary>

![Diagrama Entidade-Relacionamento do SGOS](documentacao/assets/figura1_der.png)

</details>

---

## ⚙️ 4. Máquina de Estados e Regras de Negócio

As transições de ciclo de vida das ordens de serviço são validadas diretamente na entidade de domínio [OrdemServico.java](sgos-api/src/main/java/com/tcc/sgos/models/OrdemServico.java), garantindo consistência mesmo diante de chamadas diretas à API:

```mermaid
stateDiagram-v2
    [*] --> ABERTA : Abertura da Ordem de Serviço

    ABERTA --> EM_ANDAMENTO : Iniciar Atendimento
    ABERTA --> CANCELADA : Cancelar Chamado

    EM_ANDAMENTO --> CONCLUIDA : Concluir Chamado
    EM_ANDAMENTO --> CANCELADA : Cancelar Chamado

    CONCLUIDA --> [*] : Estado Terminal (Imutável)
    CANCELADA --> [*] : Estado Terminal (Imutável)
```

Principais proteções e garantias implementadas:
- **Bloqueio de saltos e reaberturas**: tentar mover de `ABERTA` direto para `CONCLUIDA` ou modificar uma ordem já `CONCLUIDA`/`CANCELADA` retorna `HTTP 400 Bad Request` (`Regra de Negocio Violada`).
- **Prevenção de registros órfãos**: tentar excluir um cliente que possua ordens de serviço vinculadas é bloqueado tanto no domínio (`409 Conflict`) quanto pela constraint `ON DELETE RESTRICT` no banco.
- **Segurança de dados e sanitização**: senhas são ocultadas via `@JsonIgnore` e `UsuarioResponseDTO` dedicado; entradas são validadas com Bean Validation (`@Valid`) e saídas HTML são escapadas contra XSS via helper `e()`.
- **Prevenção de duplicidade (PRG)**: formulários em [index.php](sgos-web/index.php) e [nova_os.php](sgos-web/nova_os.php) adotam o padrão **Post/Redirect/Get**, impedindo reenvios acidentais ao pressionar `F5`.
- **Resiliência offline (CT-16)**: caso o backend Java esteja indisponível, o frontend captura falhas de conexão `cURL`, altera o indicador superior para **API Indisponível** e exibe alerta amigável sem quebrar com erro fatal `HTTP 500`.

---

## 🔌 5. Catálogo de Endpoints da API RESTful

| Verbo | Endpoint | Descrição | Retorno Esperado |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | Status resumido da API e mapa de endpoints | `200 OK` |
| `GET` | `/api/ordens` | Lista todas as OS ordenadas por abertura descendente *(aceita `?status=`)* | `200 OK` |
| `GET` | `/api/ordens/{id}` | Busca os detalhes completos de uma OS por ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/ordens` | Abre uma nova Ordem de Serviço (`@Valid`) | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/ordens/{id}/status` | Executa transição válida de status conforme máquina de estados | `200 OK` / `400 Bad Request` / `404` |
| `GET` | `/api/clientes` | Lista todos os clientes demandantes | `200 OK` |
| `GET` | `/api/clientes/{id}` | Busca um cliente específico por ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/clientes` | Cadastra um novo cliente demandante (`@Valid`) | `201 Created` / `400 Bad Request` |
| `DELETE` | `/api/clientes/{id}` | Remove cliente sem OS vinculadas (bloqueia órfãos) | `204 No Content` / `409 Conflict` |
| `GET` | `/api/usuarios` | Lista operadores (`GESTOR` / `TECNICO`) sem expor o campo `senha` | `200 OK` |
| `GET` | `/api/usuarios/{id}` | Busca operador por ID sem expor `senha` | `200 OK` / `404 Not Found` |
| `POST` | `/api/usuarios` | Cadastra operador validando unicidade de e-mail | `201 Created` / `409 Conflict` |

---

## 🧪 6. Validação Experimental e Suíte de Testes

### 6.1. Matriz Homologada no Artigo (CT-01 a CT-16)

| Camada Avaliada | Casos | Escopo Validado | Resultado |
| :--- | :--- | :--- | :--- |
| **Camada Relacional (MySQL)** | `CT-01` a `CT-04` | DDL, integridade referencial, carga inicial DML e UTF-8 (`utf8mb4`) | **100% Aprovado** |
| **Infraestrutura Backend (Spring Boot)** | `CT-05` a `CT-07` | Inicialização em ~4,2s, pool `SgosHikariPool` e mapeamento JPA/Hibernate | **100% Aprovado** |
| **Regras de Negócio e API REST** | `CT-08` a `CT-12` | Contratos JSON, máquina de estados, `@ControllerAdvice` e CORS | **100% Aprovado** *(latência média: **24 ms**)* |
| **Apresentação Web e Resiliência (PHP)** | `CT-13` a `CT-16` | Consumo cURL sem SQL, PRG anti-F5, status dinâmicos e backend offline | **100% Aprovado** |

### 6.2. Suíte Automatizada JUnit 5 & MockMvc (`sgos-api`)
Além da matriz experimental, o backend possui **14 testes automatizados** (`@Transactional` com rollback automático para manter a base de dados sempre limpa):
- [OrdemServicoStateMachineTest.java](sgos-api/src/test/java/com/tcc/sgos/OrdemServicoStateMachineTest.java): **4 testes unitários** cobrindo transições válidas, bloqueio de saltos ilegais e imutabilidade de estados terminais.
- [SgosApiApplicationTests.java](sgos-api/src/test/java/com/tcc/sgos/SgosApiApplicationTests.java): **10 testes de integração** validando CRUD completo, Bean Validation (`@Valid`), bloqueio de exclusão de cliente com vínculo (`409`), proteção contra vazamento de senhas e payloads de erro padronizados.

---

## 🚀 7. Como Executar Localmente

### Pré-requisitos
- **Java JDK 17+** (`java -version`)
- **PHP 8.1+** com extensão `curl` habilitada (`php -v`)
- **MySQL 8.0+** ou **MariaDB 10.4+** ativo na porta `3306`

### Passo 1 — Banco de Dados MySQL
Com o servidor MySQL ativo, importe o script SQL preservando UTF-8 bruto:

```cmd
:: No Prompt de Comando (Windows / XAMPP)
C:\xampp\mysql\bin\mysql.exe -u root --default-character-set=utf8mb4 < database\schema.sql
```
*(Em Linux/macOS: `mysql -u root --default-character-set=utf8mb4 < database/schema.sql`)*

> [!TIP]
> A carga inicial cria `3` usuários (`GESTOR` e `TECNICO`), `3` clientes corporativos e `5` ordens de serviço cobrindo todos os estados do ciclo de vida.

### Passo 2 — Backend Java (`sgos-api`)
```powershell
cd sgos-api
.\mvnw.cmd spring-boot:run
```
Para executar a suíte de testes automatizados:
```powershell
.\mvnw.cmd test
```

### Passo 3 — Frontend Web (`sgos-web`)
Em outro terminal na raiz do projeto, inicie o servidor embutido do PHP escutando em todas as interfaces de rede:
```powershell
C:\xampp\php\php.exe -S 0.0.0.0:8000 -t sgos-web
```

### Acesso Local (Computador e Celular)
- **Computador**: abra [http://localhost:8000](http://localhost:8000)
- **Celular (mesma rede Wi-Fi)**: descubra o IP local com `ipconfig` (ex.: `192.168.0.58`) e acesse `http://<IP_LOCAL>:8000` no navegador do smartphone.

---

## ☁️ 8. Deploy Gratuito em Nuvem (Render + TiDB Cloud)

O repositório está pronto para deploy contínuo via **Render Blueprint** ([render.yaml](render.yaml)) integrado ao **TiDB Cloud Starter** (banco compatível com MySQL 8 gratuito e sem cartão):

1. Crie um cluster **TiDB Cloud Starter** em [tidbcloud.com](https://tidbcloud.com/) (região `us-east-1 / Virginia`) e gere a senha em **Connect**.
2. Clique para implantar com 1 clique: [**Deploy to Render (`Marcio-Robert/tcc-sgos`)**](https://render.com/deploy?repo=https://github.com/Marcio-Robert/tcc-sgos).
3. Informe `DB_HOST`, `DB_USER` e `DB_PASSWORD` e clique em **Apply**.
4. Na primeira inicialização em um banco vazio, o componente [DataSeeder.java](sgos-api/src/main/java/com/tcc/sgos/config/DataSeeder.java) cria e popula automaticamente os dados iniciais idempotentes, enquanto [application.properties](sgos-api/src/main/resources/application.properties) e [api_client.php](sgos-web/api_client.php) adaptam automaticamente portas, TLS (`VERIFY_IDENTITY`) e hostname público (`RENDER_EXTERNAL_HOSTNAME`).

---

## 📂 9. Estrutura Final do Repositório

```text
tcc_sgos/
├── README.md                              # Documentação principal de arquitetura, execução e deploy
├── render.yaml                            # Blueprint de infraestrutura para deploy no Render
├── database/
│   └── schema.sql                         # DDL relacional (InnoDB) e carga inicial (DML UTF-8)
├── documentacao/
│   ├── Artigo_TCC2_SGOS_MarcioRobert.pdf  # Artigo científico final do TCC II
│   ├── Banner_I_ENCCTU_SGOS.pdf           # Banner oficial apresentado no I ENCCTU-UESPI
│   └── assets/                            # Logo oficial (SVG/PNG) e figuras técnicas do artigo
├── sgos-api/                              # Backend RESTful Java 17 (Spring Boot 3.3.4)
│   ├── Dockerfile                         # Build multi-stage otimizado para 512 MB RAM
│   ├── .dockerignore
│   ├── pom.xml                            # Dependências Maven e configuração Java 17
│   └── src/
│       ├── main/java/com/tcc/sgos/
│       │   ├── SgosApiApplication.java    # Ponto de entrada Spring Boot
│       │   ├── config/                    # DataSeeder idempotente e WebConfig (CORS dinâmico)
│       │   ├── controllers/               # ApiRootController, OrdemServico, Cliente e Usuario
│       │   ├── dtos/                      # Contratos de Request/Response com Bean Validation
│       │   ├── exceptions/                # GlobalExceptionHandler, BusinessException e NotFound
│       │   ├── models/                    # Entidades JPA e máquina de estados (OrdemServico)
│       │   ├── repositories/              # Repositórios Spring Data com @EntityGraph
│       │   └── services/                  # Regras de negócio e orquestração transacional
│       ├── main/resources/
│       │   └── application.properties     # Configuração parametrizada (local e TiDB Cloud)
│       └── test/java/com/tcc/sgos/
│           ├── OrdemServicoStateMachineTest.java
│           └── SgosApiApplicationTests.java
└── sgos-web/                              # Frontend PHP 8.2 + Vanilla CSS/JS (zero SQL)
    ├── Dockerfile                         # Imagem PHP 8.2 + Apache adaptável a $PORT
    ├── api_client.php                     # Cliente cURL RESTful desacoplado e escape XSS
    ├── index.php                          # Dashboard gerencial responsivo com KPIs, modais e PRG
    ├── nova_os.php                        # Página dedicada de abertura de chamados
    ├── style.css                          # Estilização pura (tema Light Clean Corporativo)
    └── assets/
        └── logo-sgos.svg                  # Emblema vetorial do sistema e favicon
```

---

## 👨‍💻 Autor e Orientação

- **Autor**: **Márcio Robert Sousa Fernandes** — Ciência da Computação / Sistemas para Internet (UESPI — CTU)
- **Orientação**: **Prof. Dr. Sérgio Barros**
- **GitHub**: [@Marcio-Robert](https://github.com/Marcio-Robert)
