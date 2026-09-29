CREATE TABLE blog (
  publicacao_id UUID PRIMARY KEY,
  resumo VARCHAR(300),
  imagem_capa_url VARCHAR(500),
  categoria VARCHAR(50),
  permitir_comentarios BOOLEAN NOT NULL DEFAULT TRUE,
  CONSTRAINT fk_blog_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id) ON DELETE CASCADE
);