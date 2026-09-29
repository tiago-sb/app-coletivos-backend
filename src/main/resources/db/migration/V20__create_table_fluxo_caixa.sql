CREATE TABLE fluxo_caixa (
  id UUID PRIMARY KEY,
  coletivo_id UUID NOT NULL,
  membro_responsavel_id UUID NOT NULL,
  tipo VARCHAR(20) NOT NULL,
  categoria VARCHAR(100) NOT NULL,
  descricao TEXT,
  valor NUMERIC(15, 2) NOT NULL,
  data_movimentacao DATE NOT NULL,
  status_ativo_inativo VARCHAR(50) NOT NULL,
  CONSTRAINT fk_fluxo_caixa_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo (id),
  CONSTRAINT fk_fluxo_caixa_membro FOREIGN KEY (membro_responsavel_id) REFERENCES membros (membro_id)
);