CREATE TABLE papel_permissao (
  papel_id UUID NOT NULL,
  permissao_id UUID NOT NULL,
  CONSTRAINT pk_papel_permissao PRIMARY KEY (papel_id, permissao_id),
  CONSTRAINT fk_papel_permissao_papel FOREIGN KEY (papel_id) REFERENCES papeis (papel_id),
  CONSTRAINT fk_papel_permissao_permissao FOREIGN KEY (permissao_id) REFERENCES permissoes (permissao_id)
);