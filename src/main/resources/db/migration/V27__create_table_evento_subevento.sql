CREATE TABLE evento_subevento (
  evento_composto_id UUID NOT NULL,
  subevento_id UUID NOT NULL,
  ordem INT,
  
  PRIMARY KEY (evento_composto_id, subevento_id),
  CONSTRAINT fk_subevento_composto FOREIGN KEY (evento_composto_id) REFERENCES evento_composto (evento_id) ON DELETE CASCADE,
  CONSTRAINT fk_subevento_evento FOREIGN KEY (subevento_id) REFERENCES evento (id) ON DELETE CASCADE,
  CONSTRAINT chk_evento_nao_contem_si_mesmo CHECK (evento_composto_id <> subevento_id)
);