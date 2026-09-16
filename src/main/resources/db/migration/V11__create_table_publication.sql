CREATE TABLE publicacao (
  id UUID PRIMARY KEY,
  evento_id UUID,
  coletivo_id UUID NOT NULL,
  titulo VARCHAR(255) NOT NULL,
  conteudo TEXT,
  tipo_publicacao VARCHAR(50),
  status_publicacao VARCHAR(50),
  visibilidade_publico VARCHAR(50),
  CONSTRAINT fk_publicacao_evento FOREIGN KEY (evento_id) REFERENCES evento (id),
  CONSTRAINT fk_publicacao_coletivo FOREIGN KEY (coletivo_id) REFERENCES coletivo (id)
);

-- Tabela de imagens anexadas à publicação
CREATE TABLE publicacao_imagem (
  id UUID PRIMARY KEY,
  publicacao_id UUID NOT NULL,
  url_imagem VARCHAR(255) NOT NULL,
  CONSTRAINT fk_publicacao_imagem_pub FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);

-- Tabela associativa entre Membro e Publicação (Autores e suas funções)
CREATE TABLE membro_publicacao (
  membro_id UUID NOT NULL,
  publicacao_id UUID NOT NULL,
  funcao_autor VARCHAR(255),
  PRIMARY KEY (membro_id, publicacao_id),
  CONSTRAINT fk_membro_pub_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id),
  CONSTRAINT fk_membro_pub_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);

-- Filha de Publicacão
CREATE TABLE artigo (
  publicacao_id UUID PRIMARY KEY,
  resumo TEXT,
  CONSTRAINT fk_artigo_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);

-- Orientadores vinculados à artigo
CREATE TABLE artigo_orientador (
  id UUID PRIMARY KEY,
  artigo_id UUID NOT NULL,
  nome_orientador VARCHAR(255) NOT NULL,
  CONSTRAINT fk_artigo_orientador_artigo FOREIGN KEY (artigo_id) REFERENCES artigo (publicacao_id)
);

-- Filha de publicação
CREATE TABLE foto (
  publicacao_id UUID PRIMARY KEY,
  legenda VARCHAR(255),
  curtidas INT DEFAULT 0,
  localizacao VARCHAR(255),
  CONSTRAINT fk_foto_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);

-- Filha de publicação
CREATE TABLE ata (
  publicacao_id UUID PRIMARY KEY,
  data DATE,
  hora_inicio TIME,
  hora_fim TIME,
  CONSTRAINT fk_ata_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);

-- Subclasse: Relatorio (Herança JOINED)
CREATE TABLE relatorio (
  publicacao_id UUID PRIMARY KEY,
  descricao TEXT,
  CONSTRAINT fk_relatorio_publicacao FOREIGN KEY (publicacao_id) REFERENCES publicacao (id)
);