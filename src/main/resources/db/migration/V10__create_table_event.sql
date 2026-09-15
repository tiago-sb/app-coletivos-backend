-- Tabela base abstrata de Eventos
CREATE TABLE evento (
  id UUID PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  localizacao VARCHAR(255),
  data_inicio DATE,
  data_fim DATE,
  hora_inicio TIME,
  hora_fim TIME,
  link_externo VARCHAR(255),
  quantidade_inscricoes INT,
  tipo_evento VARCHAR(50),
  visibilidade_publico VARCHAR(50),
  status_execucao VARCHAR(50),
  grupo_origem_id UUID,
  papel_origem_id UUID,
  grupo_alvo_id UUID,
  papel_alvo_id UUID,
  CONSTRAINT fk_evento_grupo_origem FOREIGN KEY (grupo_origem_id) REFERENCES grupo(id),
  CONSTRAINT fk_evento_papel_origem FOREIGN KEY (papel_origem_id) REFERENCES papeis(papel_id),
  CONSTRAINT fk_evento_grupo_alvo FOREIGN KEY (grupo_alvo_id) REFERENCES grupo(id),
  CONSTRAINT fk_evento_papel_alvo FOREIGN KEY (papel_alvo_id) REFERENCES papeis(papel_id)
);

-- Tabelas filhas (Estratégia JOINED)
CREATE TABLE debate (
  evento_id UUID PRIMARY KEY,
  CONSTRAINT fk_debate_evento FOREIGN KEY (evento_id) REFERENCES evento (id)
);

CREATE TABLE debatente (
  id UUID PRIMARY KEY,
  debate_id UUID NOT NULL,
  membro_id UUID,
  nome_debatente_externo VARCHAR(255),
  CONSTRAINT fk_debatente_debate FOREIGN KEY (debate_id) REFERENCES debate (evento_id),
  CONSTRAINT fk_debatente_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);

CREATE TABLE artistico (
  evento_id UUID PRIMARY KEY,
  CONSTRAINT fk_artistico_evento FOREIGN KEY (evento_id) REFERENCES evento (id)
);

CREATE TABLE artista (
  id UUID PRIMARY KEY,
  artistico_id UUID NOT NULL,
  nome_artista VARCHAR(255) NOT NULL,
  membro_id UUID,
  CONSTRAINT fk_artista_artistico FOREIGN KEY (artistico_id) REFERENCES artistico (evento_id),
  CONSTRAINT fk_artista_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);

CREATE TABLE competicao (
  evento_id UUID PRIMARY KEY,
  tipo_competicao VARCHAR(100),
  CONSTRAINT fk_competicao_evento FOREIGN KEY (evento_id) REFERENCES evento (id)
);

CREATE TABLE ranking (
  id UUID PRIMARY KEY,
  competicao_id UUID NOT NULL,
  CONSTRAINT fk_ranking_competicao FOREIGN KEY (competicao_id) REFERENCES competicao (evento_id)
);

CREATE TABLE item_ranking (
  id UUID PRIMARY KEY,
  ranking_id UUID NOT NULL,
  membro_id UUID NOT NULL,
  posicao INT NOT NULL,
  pontuacao DECIMAL(10, 2),
  CONSTRAINT fk_item_ranking_ranking FOREIGN KEY (ranking_id) REFERENCES ranking (id),
  CONSTRAINT fk_item_ranking_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);

CREATE TABLE acao_social (
  evento_id UUID PRIMARY KEY,
  publico_alvo VARCHAR(255),
  CONSTRAINT fk_acao_social_evento FOREIGN KEY (evento_id) REFERENCES evento (id)
);