package br.com.coletivos.complaint.dto;

import jakarta.validation.constraints.NotBlank;

public record DenunciaImagemRequestDto(
  @NotBlank(message = "A URL da imagem é obrigatória")
  String urlImagem
) {}