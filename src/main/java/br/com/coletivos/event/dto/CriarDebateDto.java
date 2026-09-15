package br.com.coletivos.event.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

public record CriarDebateDto(
  @NotBlank String nome,
  String descricao,
  String localizacao,
  LocalDate dataInicio,
  LocalDate dataFim,
  LocalTime horaInicio,
  LocalTime horaFim,
  String linkExterno,
  Integer quantidadeInscricoes,
  VisibilidadePublico visibilidadePublico,
  StatusExecucao statusExecucao,
  UUID grupoOrigemId,
  UUID papelOrigemId,
  UUID grupoAlvoId,
  UUID papelAlvoId,
  List<DebatenteDto> debatentes
) {}