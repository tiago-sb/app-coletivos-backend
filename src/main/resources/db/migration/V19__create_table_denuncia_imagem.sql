CREATE TABLE denuncia_imagem (
  id UUID PRIMARY KEY,
  denuncia_id UUID NOT NULL,
  url_imagem VARCHAR(500) NOT NULL,
  CONSTRAINT fk_denuncia_imagem_denuncia FOREIGN KEY (denuncia_id) REFERENCES denuncia (id) ON DELETE CASCADE
);