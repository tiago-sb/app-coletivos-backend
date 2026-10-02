package br.com.coletivos.publication.dto;

import br.com.coletivos.common.model.PrioridadeAviso;
import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public record AvisoRequestDTO(
  @NotBlank(message = "O título é obrigatório")
  @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
  String titulo,

  @NotBlank(message = "O conteúdo é obrigatório")
  String conteudo,

  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId,

  UUID eventoId,

  StatusPublicacao statusPublicacao,

  VisibilidadePublico visibilidadePublico,

  @Future(message = "A data de expiração deve ser uma data futura")
  LocalDateTime dataExpiracao,

  PrioridadeAviso prioridade,

  Boolean fixado
) {}