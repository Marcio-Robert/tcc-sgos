# ESCOPO TÉCNICO - SISTEMA DE GESTÃO DE ORDENS DE SERVIÇO (SGOS)

## 1. Visão Geral do Projeto
### 1.1. Objetivo Principal
Desenvolver um MVP (Produto Mínimo Viável) de um Sistema de Gestão de Ordens de Serviço (SGOS) para validar na prática a teoria proposta no TCC. O sistema fará a abertura, listagem e mudança de status das ordens de serviço.

### 1.2. Justificativa Tecnológica (Restrições do TCC)
Todo o código escrito deve ser um espelho exato do que foi documentado no Artigo (Capítulo 4). Não adotaremos plataformas em nuvem ou frameworks complexos no Frontend para garantir a entrega rápida e focada exclusivamente no escopo de defesa acadêmica.

## 2. Arquitetura do Sistema
### 2.1. Padrão Arquitetural (Cliente-Servidor)
A aplicação seguirá estritamente o padrão RESTful. A camada lógica (Backend) será totalmente isolada da camada de apresentação (Frontend), comunicando-se exclusivamente via requisições HTTP enviando e recebendo arquivos JSON.

### 2.2. Tecnologias, Linguagens e Bibliotecas
* **Backend (API):** Java 17, Framework Spring Boot 3.x.
  * *Dependências:* Spring Web (REST), Spring Data JPA (Persistência), MySQL Driver, Lombok (redução de código boiler-plate).
* **Banco de Dados:** MySQL (Rodando localmente via XAMPP ou MySQL nativo).
* **Frontend (Consumidor):** PHP 8+.
  * *Bibliotecas/Estilos:* HTML5, CSS3 Vanilla (focando em design premium, glassmorphism e tipografia moderna). Não usaremos frameworks JS/CSS pesados para cumprir a promessa de "PHP puro" do artigo.
  * *Comunicação:* Funções nativas HTTP (cURL) e decodificação JSON nativa (`json_decode`).

## 3. Modelagem de Dados (MySQL)
### 3.1. Dicionário de Dados (Tabelas e Tipos)
* **usuarios**
  * `id` (INT, Primary Key, Auto Increment)
  * `nome` (VARCHAR 100, Not Null)
  * `email` (VARCHAR 100, Not Null, Unique)
  * `senha` (VARCHAR 255, Not Null)
  * `perfil` (ENUM: 'GESTOR', 'TECNICO', Not Null)
* **clientes**
  * `id` (INT, Primary Key, Auto Increment)
  * `nome` (VARCHAR 100, Not Null)
  * `telefone` (VARCHAR 20)
  * `endereco` (VARCHAR 255)
* **ordens_servico**
  * `id` (INT, Primary Key, Auto Increment)
  * `descricao` (TEXT, Not Null)
  * `data_abertura` (DATETIME, Default Current_Timestamp)
  * `status` (ENUM: 'ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA')
  * `cliente_id` (INT, Foreign Key -> clientes.id)
  * `tecnico_id` (INT, Foreign Key -> usuarios.id)

### 3.2. Regras de Negócio e Relacionamentos
* **1:N (Um para Muitos):** Um cliente pode ter várias OS, mas uma OS pertence a apenas um cliente.
* **1:N (Um para Muitos):** Um técnico pode ser responsável por várias OS, mas a OS é alocada a apenas um técnico.
* O controle transacional e referencial (ACID) é garantido pelo motor InnoDB do MySQL (uso estrito de Foreign Keys).

## 4. Especificação da API RESTful (Backend Java)
### 4.1. Estrutura de Pacotes (Arquitetura em Camadas)
* `com.tcc.sgos.controllers`: Recebem as requisições HTTP (`@RestController`) e orquestram as rotas.
* `com.tcc.sgos.services`: Contêm as lógicas de negócio (`@Service`), como validar se um técnico existe antes de alocar a OS.
* `com.tcc.sgos.repositories`: Interfaces do Spring Data JPA (`@Repository`) para abstrair os comandos SQL.
* `com.tcc.sgos.models`: As classes mapeadas para o banco (`@Entity`).

### 4.2. Mapeamento de Endpoints (CRUD)
* `GET /api/ordens`: Retorna uma lista (Array JSON) de todas as ordens com os dados cruzados (Join) do cliente e técnico.
* `POST /api/ordens`: Recebe um Payload JSON para inserir uma nova ordem.
* `PUT /api/ordens/{id}/status`: Recebe um Payload JSON curto `{"status": "CONCLUIDA"}` para atualizar o estado da OS.

### 4.3. Contratos de Dados (Exemplo de Payload JSON)
Resposta padrão de sucesso (Status 200 OK) ao listar ordens:
```json
[
  {
    "id": 1,
    "descricao": "Reparo no roteador principal",
    "status": "EM_ANDAMENTO",
    "data_abertura": "2026-10-08T10:30:00",
    "cliente": { "id": 5, "nome": "Empresa XPTO" },
    "tecnico": { "id": 2, "nome": "Carlos Silva" }
  }
]
```

## 5. Interface de Usuário (Frontend PHP)
### 5.1. Estrutura de Telas e Navegação
* **Dashboard:** Painel principal para visualizar as Ordens de Serviço dinamicamente.
* **Nova OS:** Formulário limpo e responsivo para enviar o payload JSON para o Java.

### 5.2. Estilização, UI/UX e Consumo via HTTP
Foco em usabilidade moderna, sombras sutis e tipografia corporativa limpa (Google Fonts). O PHP consumirá a API e fará o *parsing* do JSON, renderizando tabelas e cards no HTML sem processamento pesado no navegador.

## 6. Plano de Execução do MVP (Passo a Passo)
1. **Configuração do Banco:** Escrever o `schema.sql` e rodar no MySQL.
2. **Codificação da API:** Gerar o Spring Boot, programar o core, testar no Postman.
3. **Construção do Dashboard:** Subir o PHP local, montar o layout CSS moderno e consumir a API.
4. **Geração dos Prints:** Capturar os cenários práticos (Figuras 1 a 4) para inserir no TCC oficial.
