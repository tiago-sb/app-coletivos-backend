package br.com.coletivos.timeline.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;

import java.time.LocalDate;
import java.util.UUID;

public record HistoriaResponseDto(
  UUID id,
  UUID linhaTemporalId,
  UUID coletivoId,
  String nome,
  String descricao,
  LocalDate dataHistoria,
  StatusAtivoInativo statusAtivoInativo
) {}