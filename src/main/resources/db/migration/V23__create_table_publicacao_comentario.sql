CREATE TABLE publicacao_comentario (
  id UUID PRIMARY KEY,
  publicacao_id UUID NOT NULL,
  membro_id UUID,
  nome_autor_anonimo VARCHAR(100),
  email_autor_anonimo VARCHAR(150),
  texto TEXT NOT NULL,
  data_comentario TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  CONSTRAINT fk_comentario_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id) ON DELETE CASCADE,
  CONSTRAINT fk_comentario_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id) ON DELETE SET NULL
);