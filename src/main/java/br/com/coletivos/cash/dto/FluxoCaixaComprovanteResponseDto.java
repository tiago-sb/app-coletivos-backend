package br.com.coletivos.cash.dto;

import java.util.UUID;

public record FluxoCaixaComprovanteResponseDto(
  UUID id,
  UUID fluxoCaixaId,
  String urlComprovante
) {}
