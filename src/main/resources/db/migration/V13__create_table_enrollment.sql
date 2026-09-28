CREATE TABLE inscreve (
  inscreve_id UUID PRIMARY KEY,
  nome VARCHAR(255) NOT NULL,
  matricula VARCHAR(255),
  cpf VARCHAR(14) NOT NULL UNIQUE
);

CREATE TABLE inscricoes (
  inscricao_id UUID PRIMARY KEY,
  evento_id UUID NOT NULL,
  membro_id UUID, -- Preenchido se for Membro
  inscreve_id UUID, -- Preenchido se for Usuário Externo
  data_inscricao TIMESTAMP NOT NULL,
  
  CONSTRAINT fk_inscricoes_evento FOREIGN KEY (evento_id) REFERENCES evento (id),
  CONSTRAINT fk_inscricoes_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id),
  CONSTRAINT fk_inscricoes_inscreve FOREIGN KEY (inscreve_id) REFERENCES inscreve (inscreve_id),
  
  -- Garante que ou é Membro OU é Externo, nunca os dois ao mesmo tempo nem nenhum dos dois
  CONSTRAINT chk_tipo_participante CHECK (
    (membro_id IS NOT NULL AND inscreve_id IS NULL) OR 
    (membro_id IS NULL AND inscreve_id IS NOT NULL)
  )
);