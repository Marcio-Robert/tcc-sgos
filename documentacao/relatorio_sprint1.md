# RELATÓRIO DE EXECUÇÃO: SPRINT 1
## Engenharia de Dados & Persistência Relacional

* **Projeto:** SGOS - Sistema de Gestão de Ordens de Serviço
* **Metodologia:** Scrum / Iterativo-Incremental
* **Fase:** Sprint 1 de 4
* **Data de Execução:** 12 de Outubro de 2026
* **Status Geral da Sprint:** **90% Concluída (Camada Técnica 100% Ativa / Pendência única de captura visual)**

---

## 1. Resumo Executivo da Sprint 1

A Sprint 1 estabeleceu com sucesso a camada de persistência relacional do SGOS no Sistema Gerenciador de Banco de Dados MySQL/MariaDB (localizado no ambiente em `C:\xampp\mysql`). Todas as estruturas de dados, restrições de integridade referencial e massas de teste foram criadas e validadas diretamente no motor de banco de dados através de execução automatizada.

---

## 2. Operações Técnicas Realizadas Automaticamente

### 2.1. Diagnóstico e Inicialização de Infraestrutura
* **Detecção:** Identificada instalação funcional do MySQL/MariaDB em `C:\xampp\mysql`.
* **Serviço:** Inicializado e mantido ativo o daemon `mysqld` na porta TCP **`3306`** (`127.0.0.1`), operando sob o motor transacional **InnoDB** com suporte integral a transações ACID.

### 2.2. Criação do Script DDL e DML (`database/schema.sql`)
* Criado o arquivo [schema.sql](file:///c:/Users/marci/Downloads/TCC/tcc_sgos/database/schema.sql) com suporte a idempotência (`CREATE DATABASE IF NOT EXISTS`, `DROP TABLE IF EXISTS` e controle de chaves com `SET FOREIGN_KEY_CHECKS`).
* Configurado o padrão de codificação universal `utf8mb4` com collation `utf8mb4_unicode_ci`.
* **Entidades Criadas:**
  1. `usuarios`: Cadastro de operadores com identificador único, nome, e-mail único, senha e perfis definidos via `ENUM('GESTOR', 'TECNICO')`.
  2. `clientes`: Cadastro de demandantes corporativos com campos de contato e endereço.
  3. `ordens_servico`: Entidade nuclear que gerencia o ciclo de atendimento com relacionamento `1:N` para clientes e técnicos, integridade referencial `ON DELETE RESTRICT ON UPDATE CASCADE`, índices em `status` e `data_abertura`, e máquina de estados via `ENUM('ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA')`.

### 2.3. Carga Inicial de Dados de Teste (Seed Data)
Foram inseridos registros reais e estruturados para permitir testes imediatos das próximas camadas:
* **3 Usuários:**
  * 1 Gestor: *Carlos Eduardo (Gestor)* (`carlos.gestor@sgos.com.br`)
  * 2 Técnicos: *Lucas Oliveira (Técnico)* e *Mariana Costa (Técnica)*
* **3 Clientes:**
  * *Tech Solutions Informática Ltda*
  * *Hospital Santa Clara*
  * *Escola Nova Geração*
* **5 Ordens de Serviço (Distribuídas nos 4 Status):**
  * OS 1: Status `ABERTA` (Manutenção preventiva em servidor RAID 5).
  * OS 2: Status `EM_ANDAMENTO` (Substituição de placa-mãe em triagem médica).
  * OS 3: Status `EM_ANDAMENTO` (Troca de switch de borda em rack corporativo).
  * OS 4: Status `CONCLUIDA` (Configuração de Wi-Fi corporativo e VLAN).
  * OS 5: Status `CANCELADA` (Ponto de fibra cancelado por contingenciamento).

### 2.4. Validação de Integridade Referencial (Teste de Caixa-Preta)
Para validar empiricamente as constraints, foi disparada uma instrução SQL tentando alocar uma ordem de serviço a um cliente inexistente (`cliente_id = 999`):
* **Resultado:** O MySQL bloqueou a inserção e retornou o erro de violação referencial:
  `ERROR 1452 (23000): Cannot add or update a child row: a foreign key constraint fails (sgos_db.ordens_servico, CONSTRAINT fk_ordem_cliente FOREIGN KEY (cliente_id) REFERENCES clientes (id))`
* **Conclusão:** Integridade referencial comprovada e em conformidade estrita com o artigo.

---

## 3. Diagrama Estrutural de Dados (DER)

Representação arquitetural das entidades implementadas:

```mermaid
erDiagram
    usuarios ||--o{ ordens_servico : "alocado a (1:N)"
    clientes ||--o{ ordens_servico : "solicita (1:N)"

    usuarios {
        int id PK
        varchar nome
        varchar email UK
        varchar senha
        enum perfil "GESTOR, TECNICO"
        datetime criado_em
    }

    clientes {
        int id PK
        varchar nome
        varchar telefone
        varchar endereco
        datetime criado_em
    }

    ordens_servico {
        int id PK
        text descricao
        datetime data_abertura
        enum status "ABERTA, EM_ANDAMENTO, CONCLUIDA, CANCELADA"
        int cliente_id FK
        int tecnico_id FK
    }
```

---

## 4. Análise de Tasks da Sprint 1 e Mapeamento de Pendências

| Identificador | Descrição da Tarefa | Status | Responsável | Detalhes / Evidência |
| :---: | :--- | :---: | :---: | :--- |
| **Task 1.1** | Criar script DDL (`schema.sql`) | **CONCLUÍDO** | Agente IA | Arquivo [database/schema.sql](file:///c:/Users/marci/Downloads/TCC/tcc_sgos/database/schema.sql) versionado no Git. |
| **Task 1.2** | Implementar carga inicial (*Seed Data*) | **CONCLUÍDO** | Agente IA | Inseridos 3 usuários, 3 clientes e 5 ordens cobrindo os 4 status. |
| **Task 1.3** | Executar script e validar constraints | **CONCLUÍDO** | Agente IA | Banco `sgos_db` populado e constraint testada com erro 1452. |
| **Task 1.4** | Gerar imagem do DER para a Figura 1 | **PENDENTE** | Usuário | Necessária captura gráfica para inclusão visual no TCC. |

### 4.1. Detalhamento da Pendência: Task 1.4
* **O que é:** Trata-se da geração do arquivo de imagem (ex: `documentacao/imagens/figura1_der.png`) representando o Diagrama Entidade-Relacionamento do banco de dados, que deve ocupar o espaço reservado para a **Figura 1** no artigo [artigo_tcc2_draft.md](file:///c:/Users/marci/Downloads/TCC/tcc_sgos/documentacao/artigo_tcc2_draft.md#L39-L41).
* **Por que é uma ação manual:** Ferramentas visuais como MySQL Workbench e phpMyAdmin rodam localmente na interface gráfica do usuário para renderizar o layout do diagrama relacional.
* **Impacto no fluxo de desenvolvimento:** **Zero bloqueio.** A pendência não impede o início imediato da Sprint 2 (Backend), pois a base de dados já está 100% pronta e operante.

---

## 5. Instruções para Conclusão da Pendência (Task 1.4)

Para liquidar a pendência da Task 1.4 a qualquer momento, execute um dos procedimentos abaixo:

### Procedimento A: MySQL Workbench (Padrão Acadêmico)
1. Abra o **MySQL Workbench**.
2. Clique no menu **Database** $\rightarrow$ **Reverse Engineer...** (ou `Ctrl + R`).
3. Conecte com `127.0.0.1:3306`, usuário `root` (sem senha).
4. Selecione o banco de dados **`sgos_db`** e clique em **Next** até a conclusão.
5. O diagrama visual com as 3 tabelas interligadas será renderizado na tela.
6. Salve a imagem através de **File** $\rightarrow$ **Export** $\rightarrow$ **Export as PNG...** na pasta `documentacao/imagens/figura1_der.png`.

### Procedimento B: phpMyAdmin (XAMPP)
1. No painel do XAMPP, inicie o **Apache**.
2. Acesse no navegador: `http://localhost/phpmyadmin/`.
3. Clique em **`sgos_db`** na barra lateral.
4. Clique na aba **Mais** $\rightarrow$ **Designer** (ou **Estruturador**).
5. Posicione as 3 tabelas harmoniosamente e capture o print da tela.

---

## 6. Verificação do Definition of Done (DoD) da Sprint 1

- [x] Banco de dados `sgos_db` criado com tabelas e integridade referencial ativas.
- [x] Tabela `ordens_servico` rejeita inserção de `cliente_id` ou `tecnico_id` inexistentes.
- [x] Dados de teste inseridos com sucesso e consultáveis via `SELECT`.
- [ ] Captura do DER gerada em alta resolução (**Única pendência visual para o documento final do TCC**).

---

## 7. Parecer para Início da Sprint 2

Com a camada de dados em pleno funcionamento, a infraestrutura atende a todos os pré-requisitos para a inicialização da **Sprint 2: Backend Core (Estrutura Java, Spring Boot e JPA)**, que construirá a API RESTful e o mapeamento objeto-relacional.
