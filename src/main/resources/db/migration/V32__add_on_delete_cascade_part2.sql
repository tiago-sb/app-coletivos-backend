ALTER TABLE inscricoes
  DROP CONSTRAINT fk_inscricoes_evento,
  ADD CONSTRAINT fk_inscricoes_evento
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_inscricoes_membro,
  ADD CONSTRAINT fk_inscricoes_membro
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_inscricoes_inscreve,
  ADD CONSTRAINT fk_inscricoes_inscreve
    FOREIGN KEY (inscreve_id) REFERENCES inscreve(inscreve_id) ON DELETE CASCADE;

ALTER TABLE agenda
  DROP CONSTRAINT fk_agenda_coletivo,
  ADD CONSTRAINT fk_agenda_coletivo
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE;

ALTER TABLE reserva
  DROP CONSTRAINT fk_reserva_agenda,
  ADD CONSTRAINT fk_reserva_agenda
    FOREIGN KEY (agenda_id) REFERENCES agenda(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_reserva_evento,
  ADD CONSTRAINT fk_reserva_evento
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE SET NULL,
  DROP CONSTRAINT fk_reserva_membro,
  ADD CONSTRAINT fk_reserva_membro
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE linha_temporal
  DROP CONSTRAINT fk_linha_temporal_coletivo,
  ADD CONSTRAINT fk_linha_temporal_coletivo
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE;

ALTER TABLE historia
  DROP CONSTRAINT fk_historia_linha_temporal,
  ADD CONSTRAINT fk_historia_linha_temporal
    FOREIGN KEY (linha_temporal_id) REFERENCES linha_temporal(id) ON DELETE CASCADE;

ALTER TABLE historia_escritor
  DROP CONSTRAINT fk_historia_escritor_membro,
  ADD CONSTRAINT fk_historia_escritor_membro
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE historia_personagem
  DROP CONSTRAINT fk_historia_personagem_membro,
  ADD CONSTRAINT fk_historia_personagem_membro
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE fluxo_caixa
  DROP CONSTRAINT fk_fluxo_caixa_coletivo,
  ADD CONSTRAINT fk_fluxo_caixa_coletivo
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_fluxo_caixa_membro,
  ADD CONSTRAINT fk_fluxo_caixa_membro
    FOREIGN KEY (membro_responsavel_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE publicacao_comentario
  DROP CONSTRAINT fk_comentario_publicacao,
  ADD CONSTRAINT fk_comentario_publicacao
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_comentario_membro,
  ADD CONSTRAINT fk_comentario_membro
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE SET NULL;

ALTER TABLE evento_academico
  DROP CONSTRAINT fk_evento_academico_evento,
  ADD CONSTRAINT fk_evento_academico_evento
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE evento_composto
  DROP CONSTRAINT fk_evento_composto_evento,
  ADD CONSTRAINT fk_evento_composto_evento
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE evento_subevento
  DROP CONSTRAINT fk_subevento_composto,
  ADD CONSTRAINT fk_subevento_composto
    FOREIGN KEY (evento_composto_id) REFERENCES evento_composto(evento_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_subevento_evento,
  ADD CONSTRAINT fk_subevento_evento
    FOREIGN KEY (subevento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE aviso
  DROP CONSTRAINT fk_aviso_publicacao,
  ADD CONSTRAINT fk_aviso_publicacao
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE evento_extensao
  DROP CONSTRAINT fk_evento_extensao_base,
  ADD CONSTRAINT fk_evento_extensao_base
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;