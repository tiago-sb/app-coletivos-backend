CREATE TABLE aviso (
  publicacao_id UUID PRIMARY KEY,
  data_expiracao TIMESTAMP,
  prioridade VARCHAR(20) NOT NULL DEFAULT 'NORMAL',
  fixado BOOLEAN NOT NULL DEFAULT FALSE,

  CONSTRAINT fk_aviso_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id) ON DELETE CASCADE,
);