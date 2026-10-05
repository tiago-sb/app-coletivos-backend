ALTER TABLE grupo 
  DROP CONSTRAINT fk_grupo_coletivo,
  ADD CONSTRAINT fk_grupo_coletivo 
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE;

ALTER TABLE filiacao 
  DROP CONSTRAINT fk_filiacao_coletivo,
  ADD CONSTRAINT fk_filiacao_coletivo 
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_filiacao_membro,
  ADD CONSTRAINT fk_filiacao_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE vinculo 
  DROP CONSTRAINT fk_vinculo_membro,
  ADD CONSTRAINT fk_vinculo_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_vinculo_grupo,
  ADD CONSTRAINT fk_vinculo_grupo 
    FOREIGN KEY (grupo_id) REFERENCES grupo(id) ON DELETE CASCADE;

ALTER TABLE vigencia 
  DROP CONSTRAINT fk_vigencia_vinculo,
  ADD CONSTRAINT fk_vigencia_vinculo 
    FOREIGN KEY (vinculo_id) REFERENCES vinculo(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_vigencia_papel,
  ADD CONSTRAINT fk_vigencia_papel 
    FOREIGN KEY (papel_id) REFERENCES papeis(papel_id) ON DELETE CASCADE;

ALTER TABLE papel_permissao 
  DROP CONSTRAINT fk_papel_permissao_papel,
  ADD CONSTRAINT fk_papel_permissao_papel 
    FOREIGN KEY (papel_id) REFERENCES papeis(papel_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_papel_permissao_permissao,
  ADD CONSTRAINT fk_papel_permissao_permissao 
    FOREIGN KEY (permissao_id) REFERENCES permissoes(permissao_id) ON DELETE CASCADE;

ALTER TABLE evento 
  DROP CONSTRAINT fk_evento_grupo_origem,
  ADD CONSTRAINT fk_evento_grupo_origem 
    FOREIGN KEY (grupo_origem_id) REFERENCES grupo(id) ON DELETE SET NULL,
  DROP CONSTRAINT fk_evento_papel_origem,
  ADD CONSTRAINT fk_evento_papel_origem 
    FOREIGN KEY (papel_origem_id) REFERENCES papeis(papel_id) ON DELETE SET NULL,
  DROP CONSTRAINT fk_evento_grupo_alvo,
  ADD CONSTRAINT fk_evento_grupo_alvo 
    FOREIGN KEY (grupo_alvo_id) REFERENCES grupo(id) ON DELETE SET NULL,
  DROP CONSTRAINT fk_evento_papel_alvo,
  ADD CONSTRAINT fk_evento_papel_alvo 
    FOREIGN KEY (papel_alvo_id) REFERENCES papeis(papel_id) ON DELETE SET NULL;

ALTER TABLE debate 
  DROP CONSTRAINT fk_debate_evento,
  ADD CONSTRAINT fk_debate_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE debatente 
  DROP CONSTRAINT fk_debatente_debate,
  ADD CONSTRAINT fk_debatente_debate 
    FOREIGN KEY (debate_id) REFERENCES debate(evento_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_debatente_membro,
  ADD CONSTRAINT fk_debatente_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE artistico 
  DROP CONSTRAINT fk_artistico_evento,
  ADD CONSTRAINT fk_artistico_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE artista 
  DROP CONSTRAINT fk_artista_artistico,
  ADD CONSTRAINT fk_artista_artistico 
    FOREIGN KEY (artistico_id) REFERENCES artistico(evento_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_artista_membro,
  ADD CONSTRAINT fk_artista_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE competicao 
  DROP CONSTRAINT fk_competicao_evento,
  ADD CONSTRAINT fk_competicao_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE ranking 
  DROP CONSTRAINT fk_ranking_competicao,
  ADD CONSTRAINT fk_ranking_competicao 
    FOREIGN KEY (competicao_id) REFERENCES competicao(evento_id) ON DELETE CASCADE;

ALTER TABLE item_ranking 
  DROP CONSTRAINT fk_item_ranking_ranking,
  ADD CONSTRAINT fk_item_ranking_ranking 
    FOREIGN KEY (ranking_id) REFERENCES ranking(id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_item_ranking_membro,
  ADD CONSTRAINT fk_item_ranking_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE;

ALTER TABLE acao_social 
  DROP CONSTRAINT fk_acao_social_evento,
  ADD CONSTRAINT fk_acao_social_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE CASCADE;

ALTER TABLE publicacao 
  DROP CONSTRAINT fk_publicacao_evento,
  ADD CONSTRAINT fk_publicacao_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE SET NULL,
  DROP CONSTRAINT fk_publicacao_coletivo,
  ADD CONSTRAINT fk_publicacao_coletivo 
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE;

ALTER TABLE publicacao_imagem 
  DROP CONSTRAINT fk_publicacao_imagem_pub,
  ADD CONSTRAINT fk_publicacao_imagem_pub 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE membro_publicacao 
  DROP CONSTRAINT fk_membro_pub_membro,
  ADD CONSTRAINT fk_membro_pub_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_membro_pub_publicacao,
  ADD CONSTRAINT fk_membro_pub_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE artigo 
  DROP CONSTRAINT fk_artigo_publicacao,
  ADD CONSTRAINT fk_artigo_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE artigo_orientador 
  DROP CONSTRAINT fk_artigo_orientador_artigo,
  ADD CONSTRAINT fk_artigo_orientador_artigo 
    FOREIGN KEY (artigo_id) REFERENCES artigo(publicacao_id) ON DELETE CASCADE;

ALTER TABLE foto 
  DROP CONSTRAINT fk_foto_publicacao,
  ADD CONSTRAINT fk_foto_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE ata 
  DROP CONSTRAINT fk_ata_publicacao,
  ADD CONSTRAINT fk_ata_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE relatorio 
  DROP CONSTRAINT fk_relatorio_publicacao,
  ADD CONSTRAINT fk_relatorio_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE CASCADE;

ALTER TABLE membro_paleta 
  DROP CONSTRAINT fk_membro_paleta_membro,
  ADD CONSTRAINT fk_membro_paleta_membro 
    FOREIGN KEY (membro_id) REFERENCES membros(membro_id) ON DELETE CASCADE,
  DROP CONSTRAINT fk_membro_paleta_paleta,
  ADD CONSTRAINT fk_membro_paleta_paleta 
    FOREIGN KEY (paleta_id) REFERENCES paleta(id) ON DELETE CASCADE;

ALTER TABLE cor 
  DROP CONSTRAINT fk_cor_paleta,
  ADD CONSTRAINT fk_cor_paleta 
    FOREIGN KEY (paleta_id) REFERENCES paleta(id) ON DELETE CASCADE;