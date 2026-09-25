CREATE TABLE paleta (
  id UUID PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  visibilidade_publico VARCHAR(50) NOT NULL DEFAULT 'INTERNO'
);

CREATE TABLE membro_paleta (
  membro_id UUID NOT NULL,
  paleta_id UUID NOT NULL,
  PRIMARY KEY (membro_id, paleta_id),
  CONSTRAINT fk_membro_paleta_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id),
  CONSTRAINT fk_membro_paleta_paleta FOREIGN KEY (paleta_id) REFERENCES paleta (id)
);

CREATE TABLE cor (
  id UUID PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  hex VARCHAR(7) NOT NULL,
  paleta_id UUID,
  CONSTRAINT fk_cor_paleta FOREIGN KEY (paleta_id) REFERENCES paleta (id)
);