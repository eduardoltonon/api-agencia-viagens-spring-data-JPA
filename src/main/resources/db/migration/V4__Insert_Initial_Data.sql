-- V4__Insert_Initial_Data.sql
-- Inserção de dados iniciais

-- Inserir destinos de exemplo
INSERT INTO destinos (nome, localizacao, descricao, preco_medio) VALUES
('Paris', 'França', 'Cidade Luz, famosa pela Torre Eiffel e museus incríveis', 3500.00),
('Tóquio', 'Japão', 'Mistura perfeita de tradição e modernidade', 4500.00),
('Nova York', 'Estados Unidos', 'A cidade que nunca dorme', 4000.00),
('Rio de Janeiro', 'Brasil', 'Cidade Maravilhosa com praias deslumbrantes', 2000.00),
('Barcelona', 'Espanha', 'Arte, arquitetura e praias mediterrâneas', 3000.00);

-- Inserir roles
INSERT INTO roles (name) VALUES
('ROLE_USER'),
('ROLE_ADMIN');

-- Inserir usuário admin (senha: admin123)
-- Senha criptografada com BCrypt
INSERT INTO usuarios (username, email, password, enabled) VALUES
('admin', 'admin@agenciaviagens.com', '$2a$10$xVNYCp/LvX9vAHQcWcnZxe9QM5xPEI7qU8BjMpD8CtjEr7YsYm7LW', true);

-- Inserir usuário comum (senha: user123)
INSERT INTO usuarios (username, email, password, enabled) VALUES
('usuario', 'usuario@agenciaviagens.com', '$2a$10$NRvB/c9GQCfGqKLjSzZOL.wYU5gqCk6M3KMxH8qX6O3LLvfvTFZhG', true);

-- Associar roles aos usuários
-- Assumindo que IDs começam em 1 e são incrementais
INSERT INTO usuario_roles (usuario_id, role_id) VALUES
(1, 2), -- admin tem ROLE_ADMIN
(1, 1), -- admin também tem ROLE_USER
(2, 1); -- usuario tem apenas ROLE_USER