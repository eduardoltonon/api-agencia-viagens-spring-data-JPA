-- V1__Create_Destino_Table.sql
-- Criação da tabela de destinos

CREATE TABLE destinos (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    localizacao VARCHAR(200) NOT NULL,
    descricao TEXT,
    preco_medio DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Índice para busca por nome
CREATE INDEX idx_destino_nome ON destinos(nome);

-- Índice para busca por localização
CREATE INDEX idx_destino_localizacao ON destinos(localizacao);