-- =====================================================================
-- PROJETO: SGOS - Sistema de Gestão de Ordens de Serviço
-- SPRINT 1: Engenharia de Dados & Persistência Relacional
-- ARQUIVO: database/schema.sql
-- DESCRIÇÃO: Script DDL (Estrutura) e DML (Carga Inicial/Seed Data)
-- SGBD: MySQL 8.x / MariaDB (Engine InnoDB - ACID)
-- =====================================================================

SET NAMES utf8mb4;

-- 1. Criação do Banco de Dados (Idempotente)
CREATE DATABASE IF NOT EXISTS sgos_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE sgos_db;

-- Desativa temporariamente a checagem de chaves estrangeiras para limpeza segura
SET FOREIGN_KEY_CHECKS = 0;

-- 2. Limpeza prévia de tabelas para garantir reexecução sem erros
DROP TABLE IF EXISTS ordens_servico;
DROP TABLE IF EXISTS clientes;
DROP TABLE IF EXISTS usuarios;

-- Reativa a verificação de chaves estrangeiras
SET FOREIGN_KEY_CHECKS = 1;

-- =====================================================================
-- 3. CRIAÇÃO DAS TABELAS (DDL)
-- =====================================================================

-- -----------------------------------------------------
-- Tabela: usuarios
-- Descrição: Operadores técnicos e administradores do SGOS
-- -----------------------------------------------------
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    perfil ENUM('GESTOR', 'TECNICO') NOT NULL DEFAULT 'TECNICO',
    criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -----------------------------------------------------
-- Tabela: clientes
-- Descrição: Pessoas físicas ou jurídicas demandantes de serviços
-- -----------------------------------------------------
CREATE TABLE clientes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    telefone VARCHAR(20),
    endereco VARCHAR(255),
    criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- -----------------------------------------------------
-- Tabela: ordens_servico
-- Descrição: Entidade central que controla o ciclo de vida dos atendimentos
-- -----------------------------------------------------
CREATE TABLE ordens_servico (
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao TEXT NOT NULL,
    data_abertura DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ABERTA', 'EM_ANDAMENTO', 'CONCLUIDA', 'CANCELADA') NOT NULL DEFAULT 'ABERTA',
    cliente_id INT NOT NULL,
    tecnico_id INT NOT NULL,
    CONSTRAINT fk_ordem_cliente 
        FOREIGN KEY (cliente_id) 
        REFERENCES clientes(id) 
        ON DELETE RESTRICT 
        ON UPDATE CASCADE,
    CONSTRAINT fk_ordem_tecnico 
        FOREIGN KEY (tecnico_id) 
        REFERENCES usuarios(id) 
        ON DELETE RESTRICT 
        ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Índices auxiliares para otimização de consultas e relatórios
CREATE INDEX idx_ordem_status ON ordens_servico(status);
CREATE INDEX idx_ordem_data ON ordens_servico(data_abertura);


-- =====================================================================
-- 4. CARGA INICIAL DE DADOS DE TESTE (SEED DATA - DML)
-- =====================================================================

-- 4.1. Inserção de Usuários Operacionais
INSERT INTO usuarios (id, nome, email, senha, perfil) VALUES
(1, 'Carlos Eduardo (Gestor)', 'carlos.gestor@sgos.com.br', '123456', 'GESTOR'),
(2, 'Lucas Oliveira (Técnico)', 'lucas.tecnico@sgos.com.br', '123456', 'TECNICO'),
(3, 'Mariana Costa (Técnica)', 'mariana.tecnico@sgos.com.br', '123456', 'TECNICO');

-- 4.2. Inserção de Clientes Corporativos
INSERT INTO clientes (id, nome, telefone, endereco) VALUES
(1, 'Tech Solutions Informática Ltda', '(11) 98765-4321', 'Av. Paulista, 1000 - Bela Vista, São Paulo - SP'),
(2, 'Hospital Santa Clara', '(11) 97654-3210', 'Rua das Flores, 500 - Jardim América, São Paulo - SP'),
(3, 'Escola Nova Geração', '(11) 96543-2109', 'Rua Rui Barbosa, 120 - Bela Vista, São Paulo - SP');

-- 4.3. Inserção de Ordens de Serviço (Cobrindo todos os estados do ciclo de vida)
INSERT INTO ordens_servico (id, descricao, data_abertura, status, cliente_id, tecnico_id) VALUES
(1, 'Manutenção preventiva no servidor de arquivos principal e verificação do volume RAID 5.', '2026-10-10 09:30:00', 'ABERTA', 1, 2),
(2, 'Substituição de placa-mãe e fonte na estação de trabalho da triagem médica.', '2026-10-11 11:15:00', 'EM_ANDAMENTO', 2, 3),
(3, 'Troca de switch de borda de 24 portas no rack do 2º andar e identificação de cabeamento.', '2026-10-11 14:00:00', 'EM_ANDAMENTO', 1, 2),
(4, 'Configuração de rede Wi-Fi corporativa para convidados com isolamento de VLAN.', '2026-10-09 16:45:00', 'CONCLUIDA', 3, 3),
(5, 'Instalação de novo ponto de rede de fibra no laboratório (cancelado por contingenciamento da diretoria).', '2026-10-08 10:00:00', 'CANCELADA', 3, 2);
