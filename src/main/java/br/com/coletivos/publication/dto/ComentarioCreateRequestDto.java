package br.com.coletivos.publication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record ComentarioCreateRequestDto(
  @NotNull(message = "O ID da publicação é obrigatório")
  UUID publicacaoId,

  UUID membroId,

  String nomeAutorAnonimo,

  String emailAutorAnonimo,

  @NotBlank(message = "O texto do comentário não pode estar em branco")
  String texto
) {}