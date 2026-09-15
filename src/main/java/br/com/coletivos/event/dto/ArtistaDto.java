package br.com.coletivos.event.dto;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public record ArtistaDto(
  @NotBlank String nomeArtista,
  UUID membroId
) {}