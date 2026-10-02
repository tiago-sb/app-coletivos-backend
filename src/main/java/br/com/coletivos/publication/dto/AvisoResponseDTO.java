package br.com.coletivos.publication.dto;

import br.com.coletivos.common.model.PrioridadeAviso;
import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import java.time.LocalDateTime;
import java.util.UUID;

public record AvisoResponseDTO(
  UUID id,
  String titulo,
  String conteudo,
  UUID coletivoId,
  String nomeColetivo,
  UUID eventoId,
  String nomeEvento,
  StatusPublicacao statusPublicacao,
  VisibilidadePublico visibilidadePublico,
  LocalDateTime dataExpiracao,
  PrioridadeAviso prioridade,
  Boolean fixado,
  Boolean expirado
) {}