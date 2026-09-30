-- Índices para otimizar buscas
CREATE INDEX idx_evento_subevento_composto ON evento_subevento(evento_composto_id);
CREATE INDEX idx_evento_subevento_filho ON evento_subevento(subevento_id);
