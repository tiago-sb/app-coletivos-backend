CREATE TABLE evento_composto (
  evento_id UUID PRIMARY KEY,
  permite_inscricao_avulsa BOOLEAN NOT NULL DEFAULT TRUE,
  CONSTRAINT fk_evento_composto_evento FOREIGN KEY (evento_id) REFERENCES evento (id) ON DELETE CASCADE
);