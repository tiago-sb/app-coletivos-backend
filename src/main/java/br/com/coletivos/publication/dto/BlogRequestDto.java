package br.com.coletivos.publication.dto;

import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.common.model.CategoriaPublicacao;

public record BlogRequestDto(
  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId,

  UUID eventoId,

  @NotBlank(message = "O título é obrigatório")
  @Size(max = 200, message = "O título deve ter no máximo 200 caracteres")
  String titulo,

  @NotBlank(message = "O conteúdo é obrigatório")
  String conteudo,

  @NotEmpty(message = "É necessário informar ao menos um autor")
  List<AutorDto> autoresIds,

  @NotNull(message = "O status da publicação é obrigatório")
  StatusPublicacao statusPublicacao,

  @NotNull(message = "A visibilidade é obrigatória")
  VisibilidadePublico visibilidadePublico,

  @Size(max = 300, message = "O resumo deve ter no máximo 300 caracteres")
  String resumo,

  String imagemCapaUrl,

  Integer tempoLeituraMinutos,

  CategoriaPublicacao categoria,

  Boolean permitirComentarios
) {}