# Diagrama Entidade-Relacionamento (DER) em Mermaid

Este arquivo fornece o código fonte em Mermaid para geração da **Figura 1** do TCC (Diagrama Estrutural de Dados).

Você pode copiar o código abaixo e colar no [Mermaid Live Editor](https://mermaid.live/) para exportar em PNG ou SVG.

---

## 1. Código Mermaid (ER Diagram)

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

## 2. Instruções Rápidas de Exportação

1. Copie o bloco de código acima.
2. Acesse: **https://mermaid.live/**
3. Cole no editor à esquerda.
4. Clique em **Actions** $\rightarrow$ **PNG** (para baixar a imagem em alta resolução).
5. Salve o arquivo em:
   `documentacao/imagens/figura1_der.png`
