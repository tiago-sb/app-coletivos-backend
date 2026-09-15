package br.com.coletivos.event.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import jakarta.validation.constraints.NotBlank;

public record AtualizarDebateDto(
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
){}