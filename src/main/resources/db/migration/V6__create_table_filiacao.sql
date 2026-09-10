CREATE TABLE filiacao (
  id UUID PRIMARY KEY,
  membro_id UUID NOT NULL,
  coletivo_id UUID NOT NULL,
  data_entrada DATE,
  data_saida DATE,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  CONSTRAINT fk_filiacao_membro FOREIGN KEY (membro_id) REFERENCES membros(membro_id),
  CONSTRAINT fk_filiacao_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo(id)
);