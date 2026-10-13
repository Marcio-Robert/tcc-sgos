# Diagramas Estruturais do Sistema (Mermaid)

Este arquivo centraliza os códigos-fonte em **Mermaid** para geração dos diagramas estruturais do projeto **SGOS**, cobrindo tanto a camada de persistência relacional (DER) quanto a camada de modelagem orientada a objetos (UML).

Você pode copiar qualquer um dos blocos abaixo e colar diretamente no **[Mermaid Live Editor](https://mermaid.live/)** para exportar em PNG ou SVG de alta resolução.

---

## 1. Diagrama Entidade-Relacionamento (DER - Camada de Banco de Dados)
> **Finalidade:** Representa o modelo lógico/físico de tabelas, chaves primárias (PK), chaves estrangeiras (FK), tipos de dados do MySQL (InnoDB) e cardinalidades relacionais.

```mermaid
erDiagram
    %% SGOS - SISTEMA DE GESTÃO DE ORDENS DE SERVIÇO
    %% PERSISTÊNCIA RELACIONAL MYSQL (ENGINE INNODB)

    usuarios ||--o{ ordens_servico : "atribui / alocado (1:N)"
    clientes ||--o{ ordens_servico : "solicita / vinculado (1:N)"

    usuarios {
        int id PK "Identificador único (Auto Increment)"
        varchar nome "Nome completo do operador"
        varchar email UK "E-mail de acesso institucional"
        varchar senha "Hash da senha de autenticação"
        enum perfil "Papel operacional: GESTOR ou TECNICO"
        datetime criado_em "Registro temporal de cadastro"
    }

    clientes {
        int id PK "Identificador único (Auto Increment)"
        varchar nome "Razão social ou nome do cliente"
        varchar telefone "Telefone para contato e suporte"
        varchar endereco "Endereço físico de atendimento"
        datetime criado_em "Registro temporal de cadastro"
    }

    ordens_servico {
        int id PK "Identificador único da Ordem (OS)"
        text descricao "Detalhamento da solicitação/falha"
        datetime data_abertura "Data e hora de abertura do chamado"
        enum status "Estado da OS: ABERTA, EM_ANDAMENTO, CONCLUIDA, CANCELADA"
        int cliente_id FK "Referência: clientes(id) [CASCADE/RESTRICT]"
        int tecnico_id FK "Referência: usuarios(id) [CASCADE/RESTRICT]"
    }
```

---

## 2. Diagrama de Classes UML (Camada de Domínio Orientada a Objetos / Backend Java)
> **Finalidade:** Representa as entidades do modelo de domínio que serão mapeadas no Spring Boot (`@Entity`), seus atributos tipados em Java, tipos enumerados (`enum`) e o relacionamento entre objetos.

```mermaid
classDiagram
    direction LR

    class PerfilUsuario {
        <<enumeration>>
        GESTOR
        TECNICO
    }

    class StatusOrdem {
        <<enumeration>>
        ABERTA
        EM_ANDAMENTO
        CONCLUIDA
        CANCELADA
    }

    class Usuario {
        -Integer id
        -String nome
        -String email
        -String senha
        -PerfilUsuario perfil
        -LocalDateTime criadoEm
    }

    class Cliente {
        -Integer id
        -String nome
        -String telefone
        -String endereco
        -LocalDateTime criadoEm
    }

    class OrdemServico {
        -Integer id
        -String descricao
        -LocalDateTime dataAbertura
        -StatusOrdem status
        -Cliente cliente
        -Usuario tecnico
    }

    Usuario "1" --> "0..*" OrdemServico : responsavelPor
    Cliente "1" --> "0..*" OrdemServico : solicita
    Usuario ..> PerfilUsuario : possui
    OrdemServico ..> StatusOrdem : estado
```

---

## 3. Instruções Rápidas de Exportação

1. Selecione e copie o código do diagrama desejado (DER ou UML).
2. Acesse: **https://mermaid.live/**
3. Cole no painel de edição (à esquerda).
4. Clique em **Actions** $\rightarrow$ **PNG** (para download em alta resolução).
5. Salve os arquivos na pasta de imagens do projeto:
   * DER: `documentacao/imagens/figura1_der.png`
   * UML: `documentacao/imagens/diagrama_classes_uml.png`
