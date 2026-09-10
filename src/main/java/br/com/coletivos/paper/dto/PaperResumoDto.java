package br.com.coletivos.paper.dto;

import java.util.UUID;

public record PaperResumoDto(
  UUID papel_id,
  String nome,
  String descricao
) {}