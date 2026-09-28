package br.com.coletivos.timeline.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record HistoriaRequestDto(
  @NotNull(message = "O ID da linha temporal é obrigatório")
  UUID linhaTemporalId,

  @NotBlank(message = "O nome da história é obrigatório")
  String nome,

  String descricao,

  @NotNull(message = "A data da história é obrigatória")
  LocalDate dataHistoria
) {}