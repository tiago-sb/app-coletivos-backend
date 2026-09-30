package br.com.coletivos.event.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record InscricaoMembroRequestDTO(
  @NotNull(message = "O ID do evento/subevento é obrigatório")
  UUID eventoId
) {}