package br.com.coletivos.publication.dto;

import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CriarArtigoDto(
  @NotBlank(message = "O título é obrigatório") String titulo,
  String conteudo,
  @NotNull (message = "O ID do coletivo é obrigatório") UUID coletivoId,
  UUID eventoId,
  StatusPublicacao statusPublicacao,
  VisibilidadePublico visibilidadePublico,
  String resumo,
  List<OrientadorDto> orientadores,
  List<AutorDto> autores
) {}
