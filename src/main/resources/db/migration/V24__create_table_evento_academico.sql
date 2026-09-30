CREATE TABLE evento_academico (
  evento_id UUID PRIMARY KEY,
  edicao INTEGER,
  sigla VARCHAR(20),
  instituicao_organizadora VARCHAR(255),
  data_limite_submissao DATE,
  taxa_inscricao NUMERIC(10, 2),
  CONSTRAINT fk_evento_academico_evento FOREIGN KEY (evento_id) REFERENCES evento (id) ON DELETE CASCADE
);