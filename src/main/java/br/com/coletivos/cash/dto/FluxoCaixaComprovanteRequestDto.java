package br.com.coletivos.cash.dto;

import jakarta.validation.constraints.NotBlank;

public record FluxoCaixaComprovanteRequestDto(
  @NotBlank(message = "A URL do comprovante é obrigatória")
  String urlComprovante
) {}