package br.com.coletivos.publication.dto;

import jakarta.validation.constraints.NotBlank;

public record ComentarioUpdateRequestDto(
  @NotBlank(message = "O texto do comentário não pode estar em branco")
  String texto
) {}