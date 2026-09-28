CREATE TABLE historia (
  id UUID PRIMARY KEY,
  linha_temporal_id UUID NOT NULL,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  data_historia DATE NOT NULL,
  status_ativo_inativo VARCHAR(50) NOT NULL,
  CONSTRAINT fk_historia_linha_temporal FOREIGN KEY (linha_temporal_id) REFERENCES linha_temporal (id)
);

CREATE TABLE historia_escritor (
  historia_id UUID NOT NULL,
  membro_id UUID NOT NULL,
  PRIMARY KEY (historia_id, membro_id),
  CONSTRAINT fk_historia_escritor_historia FOREIGN KEY (historia_id) REFERENCES historia (id) ON DELETE CASCADE,
  CONSTRAINT fk_historia_escritor_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);

CREATE TABLE historia_personagem (
  historia_id UUID NOT NULL,
  membro_id UUID NOT NULL,
  PRIMARY KEY (historia_id, membro_id),
  CONSTRAINT fk_historia_personagem_historia FOREIGN KEY (historia_id) REFERENCES historia (id) ON DELETE CASCADE,
  CONSTRAINT fk_historia_personagem_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);