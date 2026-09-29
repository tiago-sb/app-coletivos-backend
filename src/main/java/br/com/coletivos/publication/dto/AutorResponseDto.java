package br.com.coletivos.publication.dto;

import java.util.UUID;

public record AutorResponseDto(
  UUID membroId,
  String nome,
  String funcaoAutor
) {}