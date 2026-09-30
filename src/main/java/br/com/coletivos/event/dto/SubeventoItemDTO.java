package br.com.coletivos.event.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record SubeventoItemDTO(
  @NotNull(message = "O ID do subevento é obrigatório")
  UUID subeventoId,

  Integer ordem
) {}
