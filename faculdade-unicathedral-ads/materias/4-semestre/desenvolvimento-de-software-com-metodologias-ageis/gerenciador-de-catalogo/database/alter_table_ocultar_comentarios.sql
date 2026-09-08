-- =============================================
-- Atualização: Adicionar suporte para ocultar comentários
-- Rode este comando no SQL Editor do Supabase
-- =============================================

ALTER TABLE comentarios ADD COLUMN oculto BOOLEAN DEFAULT FALSE;
