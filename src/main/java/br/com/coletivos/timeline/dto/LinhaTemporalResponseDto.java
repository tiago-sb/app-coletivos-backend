package br.com.coletivos.timeline.dto;

import java.util.UUID;

public record LinhaTemporalResponseDto(
  UUID id,
  UUID coletivoId,
  String nomeColetivo
) {}