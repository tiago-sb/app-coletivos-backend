package br.com.coletivos.publication.dto;

import java.util.UUID;

public record AutorDto(
  UUID membroId,
  String funcaoAutor
) {}