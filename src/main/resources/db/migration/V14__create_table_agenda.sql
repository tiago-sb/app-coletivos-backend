CREATE TABLE agenda (
  id UUID PRIMARY KEY,
  coletivo_id UUID NOT NULL UNIQUE,
  CONSTRAINT fk_agenda_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo (id)
);