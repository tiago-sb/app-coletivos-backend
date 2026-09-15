package br.com.coletivos.event.dto;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record ItemRankingDto(
  UUID id,
  @NotNull UUID membroId,
  @NotNull Integer posicao,
  BigDecimal pontuacao
) {}