CREATE TABLE avaliacao (
    id                     UUID PRIMARY KEY,
    identificador_paciente VARCHAR(100) NOT NULL,
    data_nascimento        DATE,
    observacoes            TEXT,
    criada_em              TIMESTAMP WITH TIME ZONE NOT NULL,
    atualizada_em          TIMESTAMP WITH TIME ZONE NOT NULL,
    -- Mapa instrumentoId -> { respostas, atualizadaEm }.
    aplicacoes             JSONB NOT NULL DEFAULT '{}'::jsonb
);

CREATE INDEX idx_avaliacao_atualizada_em ON avaliacao (atualizada_em DESC);
