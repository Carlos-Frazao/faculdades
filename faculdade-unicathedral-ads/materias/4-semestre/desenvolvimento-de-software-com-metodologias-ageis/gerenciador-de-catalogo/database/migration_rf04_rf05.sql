-- Migração RF04 e RF05: usuários públicos, comentários e curtidas.
-- Execute este arquivo uma vez no SQL Editor do Supabase.
-- A migração não remove nem renomeia tabelas/colunas existentes.

BEGIN;

-- Contas existentes continuam sendo administradores.
ALTER TABLE usuarios
    ADD COLUMN IF NOT EXISTS nome VARCHAR(100),
    ADD COLUMN IF NOT EXISTS tipo VARCHAR(10) NOT NULL DEFAULT 'admin';

UPDATE usuarios
SET nome = login
WHERE nome IS NULL OR btrim(nome) = '';

ALTER TABLE usuarios
    ALTER COLUMN nome SET NOT NULL;

ALTER TABLE usuarios
    DROP CONSTRAINT IF EXISTS usuarios_tipo_check;

ALTER TABLE usuarios
    ADD CONSTRAINT usuarios_tipo_check
    CHECK (tipo IN ('admin', 'usuario'));

CREATE UNIQUE INDEX IF NOT EXISTS usuarios_login_unico_idx
    ON usuarios (login);

-- RF04: comentários publicados por usuários públicos em séries.
CREATE TABLE IF NOT EXISTS comentarios (
    idcomentarios SERIAL PRIMARY KEY,
    conteudo TEXT NOT NULL CHECK (char_length(btrim(conteudo)) BETWEEN 1 AND 1000),
    data_criacao TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    idusuarios_autor INTEGER NOT NULL,
    series_idseries INTEGER NOT NULL,
    CONSTRAINT comentarios_autor_fk
        FOREIGN KEY (idusuarios_autor)
        REFERENCES usuarios (idusuarios)
        ON DELETE CASCADE,
    CONSTRAINT comentarios_serie_fk
        FOREIGN KEY (series_idseries)
        REFERENCES series (idseries)
        ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS comentarios_serie_data_idx
    ON comentarios (series_idseries, data_criacao DESC);

-- RF05: cada usuário pode curtir uma série apenas uma vez.
CREATE TABLE IF NOT EXISTS curtidas (
    idcurtidas SERIAL PRIMARY KEY,
    data_criacao TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    idusuarios_autor INTEGER NOT NULL,
    series_idseries INTEGER NOT NULL,
    CONSTRAINT curtidas_autor_fk
        FOREIGN KEY (idusuarios_autor)
        REFERENCES usuarios (idusuarios)
        ON DELETE CASCADE,
    CONSTRAINT curtidas_serie_fk
        FOREIGN KEY (series_idseries)
        REFERENCES series (idseries)
        ON DELETE CASCADE,
    CONSTRAINT curtidas_usuario_serie_unica
        UNIQUE (idusuarios_autor, series_idseries)
);

CREATE INDEX IF NOT EXISTS curtidas_serie_idx
    ON curtidas (series_idseries);

-- O navegador não usa a Data API do Supabase neste projeto.
-- RLS evita acesso direto por chaves anon/authenticated sem políticas.
ALTER TABLE comentarios ENABLE ROW LEVEL SECURITY;
ALTER TABLE curtidas ENABLE ROW LEVEL SECURITY;

COMMIT;
