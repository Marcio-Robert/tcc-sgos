<p align="center">
  <img src="documentacao/logo-sgos.png" alt="Logo SGOS" width="380" />
</p>

# SGOS — Sistema de Gestão de Ordens de Serviço

[![Java](https://img.shields.io/badge/Java-17-orange.svg?style=flat-square&logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen.svg?style=flat-square&logo=springboot)](https://spring.io/projects/spring-boot)
[![PHP](https://img.shields.io/badge/PHP-8.2-blue.svg?style=flat-square&logo=php)](https://www.php.net/)
[![MySQL](https://img.shields.io/badge/MySQL-InnoDB%208.0+-blueviolet.svg?style=flat-square&logo=mysql)](https://www.mysql.com/)
[![Tests](https://img.shields.io/badge/Tests-14%20Passing-success.svg?style=flat-square)](https://github.com/Marcio-Robert/tcc-sgos)
[![License](https://img.shields.io/badge/License-MIT-lightgrey.svg?style=flat-square)](LICENSE)

O **SGOS (Sistema de Gestão de Ordens de Serviço)** é uma aplicação full-stack desenvolvida como projeto prático de Trabalho de Conclusão de Curso (TCC), fundamentada em uma **arquitetura desacoplada e distribuída** que integra um backend corporativo em **Java 17 (Spring Boot 3)** e um frontend responsivo e moderno em **PHP 8 + Vanilla CSS/JS**, comunicando-se exclusivamente via **API RESTful JSON** (Maturidade de Richardson Nível 2).

A interface adota a estética **Light Clean Corporativo**, projetada especificamente para oferecer alta usabilidade, legibilidade operacional e total responsividade (desktop e smartphone) sem dependência de bibliotecas ou frameworks externos pesados.

---

## 🏛️ Arquitetura da Solução

O projeto segue à risca o princípio de **baixo acoplamento e alta coesão**:
- O frontend em PHP **não possui nenhuma conexão direta com o banco de dados** (zero drivers PDO/MySQLi no frontend). Toda leitura e mutação trafega por requisições HTTP RESTful via `cURL`.
- O backend Java encapsula todas as regras de negócio, validações de integridade (`spring-boot-starter-validation`), segurança de dados (DTOs estritos sem vazamento de senhas) e persistência relacional com **Spring Data JPA / Hibernate** e pool **HikariCP**.
- A persistência relacional utiliza **MySQL (InnoDB)** com integridade referencial estrita (`ON DELETE RESTRICT ON UPDATE CASCADE`) e charset `utf8mb4_unicode_ci`.

```mermaid
flowchart LR
    subgraph Cliente ["Camada de Apresentação"]
        BrowserDesktop["Navegador Desktop\n(1440×900)"]
        BrowserMobile["Navegador Mobile\n(Smartphone / 390×844)"]
    end

    subgraph Frontend ["Frontend Web (PHP 8)"]
        WebServer["Servidor Embutido / Apache\nPorta 8000"]
        PHPClient["api_client.php\n(cURL HTTP/REST Client)"]
        CSSJS["Vanilla CSS & JS\n(Light Clean Corporativo)"]
    end

    subgraph Backend ["Backend API (Java Spring Boot)"]
        SpringAPI["sgos-api\nPorta 8080"]
        Controllers["Controllers REST\n(/api/ordens, /api/clientes, /api/usuarios)"]
        Domain["Regras de Negócio & DTOs\n(Máquina de Estados da OS)"]
        JPA["Spring Data JPA & HikariCP\n(FetchType.LAZY + EntityGraphs)"]
    end

    subgraph Banco ["Persistência de Dados"]
        MySQL[("MySQL 8.0+ / MariaDB\nInnoDB • Porta 3306\nsgos_db")]
    end

    BrowserDesktop --> WebServer
    BrowserMobile --> WebServer
    WebServer --> CSSJS
    WebServer --> PHPClient
    PHPClient -- "JSON over HTTP (GET/POST/PUT/DELETE)" --> SpringAPI
    SpringAPI --> Controllers
    Controllers --> Domain
    Domain --> JPA
    JPA -- "JDBC / SQL Nativo" --> MySQL
```

---

## 📊 Modelo Entidade-Relacionamento (DER)

O banco de dados relacional é estruturado em conformidade estrita com o Anexo A do artigo do TCC:

```mermaid
erDiagram
    USUARIOS ||--o{ ORDENS_SERVICO : "atribui / atende (1:N)"
    CLIENTES ||--o{ ORDENS_SERVICO : "demanda / abre (1:N)"

    USUARIOS {
        BIGINT id PK "AUTO_INCREMENT"
        VARCHAR_120 nome "NOT NULL"
        VARCHAR_120 email "NOT NULL, UNIQUE"
        VARCHAR_255 senha "NOT NULL"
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
        DATETIME data_fechamento "NULL"
        ENUM status "'ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA' NOT NULL"
        BIGINT cliente_id FK "NOT NULL (ON DELETE RESTRICT)"
        BIGINT tecnico_id FK "NOT NULL (ON DELETE RESTRICT)"
    }
```

---

## ⚙️ Máquina de Estados e Ciclo de Vida da OS

Para garantir a consistência das operações técnicas, as ordens de serviço obedecem a uma máquina de estados finita validada tanto na camada de domínio da entidade Java (`OrdemServico`) quanto na API e na interface:

```mermaid
stateDiagram-v2
    [*] --> ABERTA : Abertura da Ordem de Serviço
    
    ABERTA --> EM_ANDAMENTO : Iniciar Atendimento
    ABERTA --> CANCELADA : Cancelar Chamado
    
    EM_ANDAMENTO --> CONCLUIDA : Concluir Chamado (registra data_fechamento)
    EM_ANDAMENTO --> CANCELADA : Cancelar Chamado
    
    CONCLUIDA --> [*] : Estado Terminal (Imutável)
    CANCELADA --> [*] : Estado Terminal (Imutável)
```

- **Saltos inválidos bloqueados**: A tentativa de mudar diretamente de `ABERTA` para `CONCLUIDA` ou alterar ordens em estado terminal retorna `HTTP 400 Bad Request` com payload padronizado (`Regra de Negócio Violada`).

---

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos
- **Java JDK 17** ou superior instalado (`java -version`);
- **PHP 8.1** ou superior com extensão `curl` habilitada (`php -v`);
- **MySQL 8.0+** ou **MariaDB 10.4+** em execução na porta `3306`;
- Terminal Windows (PowerShell / Prompt de Comando) ou Bash (Linux/macOS).

---

### Passo 1: Inicialização do Banco de Dados
Certifique-se de que o serviço MySQL está ativo. Em seguida, execute o script SQL com as definições de tabela e a carga inicial de testes:

```cmd
:: No Prompt de Comando (usando o cliente mysql do XAMPP preservando bytes UTF-8 brutos)
C:\xampp\mysql\bin\mysql.exe -u root --default-character-set=utf8mb4 < database\schema.sql
```
*(Ou execute `SOURCE database/schema.sql;` diretamente no console do MySQL/phpMyAdmin).*

A carga inicial cria:
- **3 usuários**: 1 Gestor e 2 Técnicos;
- **3 clientes corporativos**: Tech Solutions, Hospital Santa Clara e Escola Nova Geração;
- **5 ordens de serviço**: cobrindo todos os status (`ABERTA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`).

---

### Passo 2: Executar o Backend Java (`sgos-api`)
Navegue até a pasta da API e inicie a aplicação Spring Boot:

```powershell
cd sgos-api
.\mvnw.cmd spring-boot:run
```
*(No Linux/macOS: `./mvnw spring-boot:run`)*

A API estará pronta e respondendo em `http://127.0.0.1:8080/api/ordens`.

> [!TIP]
> Para rodar a suite completa de testes automatizados (unitários de máquina de estados + integração transacional sem poluição de base):
> ```powershell
> .\mvnw.cmd test
> ```

---

### Passo 3: Executar o Frontend Web (`sgos-web`)
Em um novo terminal, inicie o servidor embutido do PHP apontando para a pasta `sgos-web`:

```powershell
# Inicia escutando em todas as interfaces de rede para permitir acesso mobile
& "C:\xampp\php\php.exe" -S 0.0.0.0:8000 -t sgos-web
```
*(No Linux/macOS: `php -S 0.0.0.0:8000 -t sgos-web`)*

---

## 📱 Instruções de Acesso

### 💻 Acesso pelo Computador (Desktop / Notebook)
Abra qualquer navegador moderno (Chrome, Edge, Firefox) e acesse:
```
http://localhost:8000
```
- Você verá o dashboard completo com o tema **Light Clean Corporativo**, telemetria de latência da API em tempo real, 5 cards de KPI clicáveis, busca instantânea e ações rápidas para cadastrar clientes e abrir/avançar chamados.

---

### 📲 Acesso pelo Celular (Smartphone na Rede Wi-Fi)
Você pode utilizar o SGOS no seu celular pessoal sem precisar instalar nenhum aplicativo, aproveitando a responsividade completa da aplicação web:

1. **Certifique-se de que o computador e o celular estão conectados na mesma rede Wi-Fi / local**.
2. No computador, abra um terminal e descubra o endereço IP local:
   ```powershell
   ipconfig
   ```
   *(Localize o **Endereço IPv4** do adaptador de rede Wi-Fi, por exemplo: `192.168.1.15`).*
3. No navegador do seu celular (Chrome, Safari, etc.), digite o endereço:
   ```
   http://192.168.1.15:8000
   ```
   *(Substitua `192.168.1.15` pelo seu IP local real).*
4. **Experiência Mobile Otimizada**:
   - Os cards de métricas se reorganizam verticalmente;
   - A tabela de ordens converte-se automaticamente em **cartões de atendimento** com rótulos destacados (`data-label`), facilitando o toque nos botões de avanço de status (`Iniciar`, `Concluir`, `Cancelar`);
   - Total ausência de rolagem horizontal quebrada (`overflow-x: hidden`).

---

## 🛡️ Resiliência Operacional (Caso de Teste CT-16)

O sistema possui tratamento amigável de contingência:
- Caso o backend Java fique temporariamente indisponível ou seja reiniciado, a interface PHP **não sofre interrupção por erro fatal (HTTP 500)**.
- O badge superior comuta para **API Indisponível** (em tom neutro/âmbar) e exibe um alerta claro de conectividade ao usuário, desabilitando submissões até o restabelecimento do serviço.

---

## ☁️ Deploy Gratuito na Nuvem (Render + TiDB Cloud)

O repositório inclui suporte nativo para deploy **100% gratuito** na internet usando **TiDB Cloud Starter** (MySQL compatível permanente sem cartão) e **Render Blueprint (`render.yaml`)**:

1. **Banco MySQL na Nuvem**:
   - Crie um cluster gratuito em [tidbcloud.com](https://tidbcloud.com/) (*TiDB Cloud Starter*, região `Virginia / us-east-1`).
   - Copie os 3 dados de conexão: `Host`, `User` e `Password` (a porta padrão é `4000`).
2. **Deploy em 1 Clique no Render**:
   - Acesse **[Deploy to Render (Marcio-Robert/tcc-sgos)](https://render.com/deploy?repo=https://github.com/Marcio-Robert/tcc-sgos)**.
   - Cole `DB_HOST`, `DB_USER` e `DB_PASSWORD` quando solicitado e clique em **Apply**.
   - Na primeira subida, a API Java cria as tabelas e popula os dados iniciais automaticamente via `DataSeeder`.

> [!NOTE]
> No plano gratuito do Render, os containers hibernam após **15 minutos sem uso** e levam cerca de 30–50 segundos para acordar no primeiro acesso.

---

## 📂 Estrutura de Pastas do Repositório

```text
tcc_sgos/
├── README.md                      # Documentação técnica e operacional completa
├── database/
│   └── schema.sql                 # DDL (tabelas e índices) + DML (dados de teste)
├── documentacao/
│   ├── artigo_tcc2_draft.md       # Artigo científico do TCC completo
│   ├── Artigo_tcc2_MarcioRobert.* # Versões Word (.docx) e PDF formatadas (ABNT)
│   └── banner/                    # Banners acadêmicos para apresentação oficial
├── sgos-api/                      # Backend RESTful Java 17 (Spring Boot 3.3.4)
│   ├── pom.xml                    # Dependências Maven (Spring Boot, Validation, JPA, MySQL)
│   └── src/
│       ├── main/java/com/tcc/sgos/
│       │   ├── config/            # WebConfig com CORS dinâmico
│       │   ├── controllers/       # OrdemServicoController, ClienteController, UsuarioController
│       │   ├── dtos/              # DTOs de Request/Response com Bean Validation
│       │   ├── exceptions/        # GlobalExceptionHandler (@ControllerAdvice RFC 7807)
│       │   ├── models/            # Entidades JPA (OrdemServico, Cliente, Usuario)
│       │   ├── repositories/      # Repositórios Spring Data com @EntityGraph
│       │   └── services/          # Camada de serviços e regras de negócio
│       └── test/java/com/tcc/sgos/
│           ├── OrdemServicoStateMachineTest.java # Testes unitários da máquina de estados
│           └── SgosApiApplicationTests.java      # Testes de integração transacionais
└── sgos-web/                      # Frontend PHP 8 + Vanilla CSS/JS
    ├── api_client.php             # Cliente cURL HTTP/REST desacoplado e sanitização
    ├── index.php                  # Dashboard principal corporativo com modais e PRG
    ├── nova_os.php                # Formulário dedicado para abertura de chamados
    └── style.css                  # Folha de estilo pura (Tema Light Clean Corporativo)
```

---

## 👨‍💻 Autor

**Márcio Robert**  
Trabalho de Conclusão de Curso (TCC) — Gestão de Tecnologia da Informação  
GitHub: [@Marcio-Robert](https://github.com/Marcio-Robert)
