package br.com.coletivos.auth.dto;

import java.util.UUID;

public record GrupoResumoDto(
  UUID id,
  String nome,
  UUID coletivoId,
  String nomeColetivo
){}