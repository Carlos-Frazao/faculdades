-- PostgreSQL Script (convertido do MySQL Workbench)
-- Projeto: Catálogo de Séries
-- Data original: qua 22 jul 2026 00:19:51

-- =============================================
-- Criar o banco de dados
-- =============================================
-- Rode este comando ANTES de executar o resto do script:
-- CREATE DATABASE catalogo_serie;
-- Depois conecte no banco: \c catalogo_serie

-- =============================================
-- Tabela: usuarios
-- =============================================
-- Armazena os administradores do sistema
CREATE TABLE IF NOT EXISTS usuarios (
  idusuarios SERIAL PRIMARY KEY,      -- SERIAL = auto incremento do PostgreSQL
  login VARCHAR(50) NOT NULL,
  senha VARCHAR(255) NOT NULL
);

-- =============================================
-- Tabela: series
-- =============================================
-- Armazena as séries/filmes do catálogo
CREATE TABLE IF NOT EXISTS series (
  idseries SERIAL PRIMARY KEY,
  titulo VARCHAR(100) NOT NULL,
  descricao VARCHAR(150) NOT NULL,     -- TEXT(150) no MySQL vira VARCHAR(150)
  ano_lancamento INT NOT NULL,
  genero VARCHAR(50),                  -- Gênero da série/filme (Ação, Comédia, etc.)
  url_capa VARCHAR(255)
);

-- =============================================
-- Tabela: personagens
-- =============================================
-- Armazena os personagens vinculados às séries
CREATE TABLE IF NOT EXISTS personagens (
  idpersonagens SERIAL PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  url_foto VARCHAR(500),
  descricao TEXT,
  series_idseries INT NOT NULL,
  CONSTRAINT fk_personagens_series
    FOREIGN KEY (series_idseries)
    REFERENCES series (idseries)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION
);

-- Índice para acelerar buscas por série na tabela personagens
CREATE INDEX IF NOT EXISTS fk_personagens_series_idx
  ON personagens (series_idseries);

-- =============================================
-- Inserir um usuário admin padrão para testes
-- A senha abaixo é o hash de '123456' gerado com password_hash() do PHP
-- =============================================
-- Descomente a linha abaixo se quiser criar um admin de teste:
-- INSERT INTO usuarios (login, senha) VALUES ('admin', '$2y$10$exemplo_hash_aqui');
