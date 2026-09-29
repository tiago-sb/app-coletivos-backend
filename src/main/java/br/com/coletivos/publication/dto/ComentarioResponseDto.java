package br.com.coletivos.publication.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;

import java.time.LocalDateTime;
import java.util.UUID;

public record ComentarioResponseDto(
  UUID id,
  UUID publicacaoId,
  UUID membroId,
  String nomeAutor,
  String emailAutor,
  String texto,
  LocalDateTime dataComentario,
  StatusAtivoInativo statusAtivoInativo
) {}