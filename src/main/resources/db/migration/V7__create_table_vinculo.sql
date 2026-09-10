CREATE TABLE vinculo (
  id UUID PRIMARY KEY,
  membro_id UUID NOT NULL,
  grupo_id UUID NOT NULL,
  data_inicio DATE,
  data_fim DATE,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  CONSTRAINT fk_vinculo_membro FOREIGN KEY (membro_id) REFERENCES membros(membro_id),
  CONSTRAINT fk_vinculo_grupo FOREIGN KEY (grupo_id) REFERENCES grupo(id)
);