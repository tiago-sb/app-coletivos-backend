CREATE TABLE evento_extensao (
  evento_id UUID PRIMARY KEY,
  carga_horaria INT NOT NULL,
  unidade_proponente VARCHAR(150),             -- Departamento, Centro ou Pró-Reitoria responsável
  CONSTRAINT fk_evento_extensao_base FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE
);