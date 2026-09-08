CREATE TABLE permissoes (
  permissao_id UUID PRIMARY KEY,
  nome VARCHAR(255) NOT NULL UNIQUE,
  descricao TEXT
);