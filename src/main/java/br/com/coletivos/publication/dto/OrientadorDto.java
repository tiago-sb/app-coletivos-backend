package br.com.coletivos.publication.dto;

import jakarta.validation.constraints.NotBlank;

public record OrientadorDto(
  @NotBlank(message = "O nome do orientador é obrigatório") String nomeOrientador
) {}