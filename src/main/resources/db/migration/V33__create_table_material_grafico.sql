CREATE TABLE material_grafico (
  id UUID PRIMARY KEY,
  coletivo_id UUID NOT NULL,
  evento_id UUID,
  publicacao_id UUID,
  designer_responsavel_id UUID,
  titulo VARCHAR(255) NOT NULL,
  descricao TEXT,
  tipo_material VARCHAR(50) NOT NULL,
  formato VARCHAR(30),
  url_arquivo VARCHAR(500) NOT NULL,
  url_arquivo_fonte VARCHAR(500),
  status_ativo_inativo VARCHAR(50) NOT NULL DEFAULT 'ATIVO',
  data_criacao TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

  CONSTRAINT fk_material_grafico_coletivo 
    FOREIGN KEY (coletivo_id) REFERENCES coletivo(id) ON DELETE CASCADE,

  CONSTRAINT fk_material_grafico_evento 
    FOREIGN KEY (evento_id) REFERENCES evento(id) ON DELETE SET NULL,

  CONSTRAINT fk_material_grafico_publicacao 
    FOREIGN KEY (publicacao_id) REFERENCES publicacao(id) ON DELETE SET NULL,

  CONSTRAINT fk_material_grafico_designer 
    FOREIGN KEY (designer_responsavel_id) REFERENCES membros(membro_id) ON DELETE SET NULL
);