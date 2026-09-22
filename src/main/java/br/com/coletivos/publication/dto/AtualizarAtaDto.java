package br.com.coletivos.publication.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.validation.constraints.NotBlank;

public record AtualizarAtaDto(
  @NotBlank(message = "O título é obrigatório") String titulo,
  String conteudo,
  UUID eventoId,
  List<AutorDto> autores,
  StatusPublicacao statusPublicacao,
  VisibilidadePublico visibilidadePublico,
  LocalDate data,
  LocalTime horaInicio,
  LocalTime horaFim
) {}