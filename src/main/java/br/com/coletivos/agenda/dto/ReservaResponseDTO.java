package br.com.coletivos.agenda.dto;

import br.com.coletivos.common.model.StatusExecucao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record ReservaResponseDTO(
  UUID id,
  UUID agendaId,
  UUID coletivoId,
  UUID eventoId,
  String nomeEvento,
  UUID membroId,
  String nomeMembro,
  String nome,
  String descricao,
  LocalDate dataInicio,
  LocalDate dataFim,
  LocalTime horaInicio,
  LocalTime horaFim,
  StatusExecucao statusExecucao
) {}