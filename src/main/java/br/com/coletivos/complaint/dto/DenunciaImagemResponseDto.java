package br.com.coletivos.complaint.dto;

import java.util.UUID;

public record DenunciaImagemResponseDto(
  UUID id,
  UUID denunciaId,
  String urlImagem
) {}