package br.com.coletivos.complaint.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusAtivoInativo;

public record DenunciaResponseDto(
  UUID id,
  String titulo,
  String conteudo,
  LocalDateTime data,
  StatusAtivoInativo statusAtivoInativo,
  List<DenunciaImagemResponseDto> imagens
) {}