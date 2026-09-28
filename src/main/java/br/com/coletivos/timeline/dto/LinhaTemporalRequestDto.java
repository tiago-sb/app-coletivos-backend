package br.com.coletivos.timeline.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record LinhaTemporalRequestDto(
  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId
) {}