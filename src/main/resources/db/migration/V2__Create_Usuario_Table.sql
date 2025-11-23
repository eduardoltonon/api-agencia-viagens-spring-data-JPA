-- V2__Create_Usuario_Table.sql
-- Criação da tabela de usuários para autenticação

CREATE TABLE usuarios (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN DEFAULT true,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índice para busca por username
CREATE INDEX idx_usuario_username ON usuarios(username);

-- Índice para busca por email
CREATE INDEX idx_usuario_email ON usuarios(email);
