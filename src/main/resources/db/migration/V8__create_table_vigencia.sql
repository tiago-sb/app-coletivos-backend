CREATE TABLE vigencia (
  id UUID PRIMARY KEY,
  vinculo_id UUID NOT NULL,
  papel_id UUID NOT NULL,
  data_inicio DATE NOT NULL,
  data_fim DATE,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  CONSTRAINT fk_vigencia_vinculo FOREIGN KEY (vinculo_id) REFERENCES vinculo(id),
  CONSTRAINT fk_vigencia_papel FOREIGN KEY (papel_id) REFERENCES papeis(papel_id)
);