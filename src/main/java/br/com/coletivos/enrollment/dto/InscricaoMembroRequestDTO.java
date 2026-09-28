package br.com.coletivos.enrollment.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record InscricaoMembroRequestDTO(
  @NotNull(message = "O ID do evento é obrigatório")
  UUID eventoId
) {}