CREATE TABLE reserva (
  id UUID PRIMARY KEY,
  agenda_id UUID NOT NULL,
  evento_id UUID,
  membro_id UUID NOT NULL,
  nome VARCHAR(255) NOT NULL,
  descricao TEXT,
  data_inicio DATE NOT NULL,
  data_fim DATE NOT NULL,
  hora_inicio TIME NOT NULL,
  hora_fim TIME NOT NULL,
  status_execucao VARCHAR(50) NOT NULL,
  CONSTRAINT fk_reserva_agenda FOREIGN KEY (agenda_id) REFERENCES agenda (id),
  CONSTRAINT fk_reserva_evento FOREIGN KEY (evento_id) REFERENCES evento (id),
  CONSTRAINT fk_reserva_membro FOREIGN KEY (membro_id) REFERENCES membros (membro_id)
);