CREATE TABLE coletivo (
  id UUID PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  data_inicio DATE,
  data_fim DATE,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO'
);