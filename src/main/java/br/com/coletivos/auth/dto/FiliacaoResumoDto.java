package br.com.coletivos.auth.dto;

import java.util.UUID;

public record FiliacaoResumoDto(
  UUID coletivoId,
  String nomeColetivo,
  String statusAtivoInativo
) {}