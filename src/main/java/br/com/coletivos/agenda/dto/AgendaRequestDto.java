package br.com.coletivos.agenda.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record AgendaRequestDto(
  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId
) {}