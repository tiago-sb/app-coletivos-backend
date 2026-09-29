package br.com.coletivos.publication.dto;

import br.com.coletivos.common.model.CategoriaPublicacao;
import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import java.util.List;
import java.util.UUID;

public record BlogResponseDto(
  UUID id,
  UUID coletivoId,
  String nomeColetivo,
  UUID eventoId,
  String titulo,
  String conteudo,
  List<AutorResponseDto> autores,
  StatusPublicacao statusPublicacao,
  VisibilidadePublico visibilidadePublico,
  String resumo,
  String imagemCapaUrl,
  CategoriaPublicacao categoria,
  Boolean permitirComentarios,
  long totalComentarios
) {}