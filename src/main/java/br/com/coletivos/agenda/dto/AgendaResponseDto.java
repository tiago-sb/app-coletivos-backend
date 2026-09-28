package br.com.coletivos.agenda.dto;

import java.util.UUID;

public record AgendaResponseDto(
  UUID id,
  UUID coletivoId,
  String nomeColetivo
) {}