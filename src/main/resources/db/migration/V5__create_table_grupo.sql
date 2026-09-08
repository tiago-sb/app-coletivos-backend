CREATE TABLE grupo (
  id UUID PRIMARY KEY,
  coletivo_id UUID NOT NULL,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  CONSTRAINT fk_grupo_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE
);