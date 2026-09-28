CREATE TABLE linha_temporal (
  id UUID PRIMARY KEY,
  coletivo_id UUID NOT NULL UNIQUE,
  CONSTRAINT fk_linha_temporal_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo (id)
);