package br.com.coletivos.publication.dto;

import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.validation.constraints.NotBlank;

public record AtualizarFotoDto(
  @NotBlank(message = "O título é obrigatório") String titulo,
  String conteudo,
  UUID eventoId,
  List<AutorDto> autores,
  StatusPublicacao statusPublicacao,
  VisibilidadePublico visibilidadePublico,
  String legenda,
  Integer curtidas,
  String localizacao
) {}