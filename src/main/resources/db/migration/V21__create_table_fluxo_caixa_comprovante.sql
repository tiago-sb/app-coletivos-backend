CREATE TABLE fluxo_caixa_comprovante (
  id UUID PRIMARY KEY,
  fluxo_caixa_id UUID NOT NULL,
  url_comprovante VARCHAR(500) NOT NULL,
  CONSTRAINT fk_fluxo_caixa_comprovante_fluxo FOREIGN KEY (fluxo_caixa_id) REFERENCES fluxo_caixa (id) ON DELETE CASCADE
);