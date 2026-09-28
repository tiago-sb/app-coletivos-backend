package br.com.coletivos.agenda.dto;

import br.com.coletivos.common.model.StatusExecucao;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record ReservaRequestDTO(
  @NotNull(message = "O ID da agenda é obrigatório")
  UUID agendaId,
  
  UUID eventoId,
  
  @NotNull(message = "O ID do membro responsável é obrigatório")
  UUID membroId,
  
  @NotBlank(message = "O nome da reserva é obrigatório")
  String nome,
  
  String descricao,
  
  @NotNull(message = "A data de início é obrigatória")
  LocalDate dataInicio,

  @NotNull(message = "A data de fim é obrigatória")
  LocalDate dataFim,

  @NotNull(message = "A hora de início é obrigatória")
  LocalTime horaInicio,

  @NotNull(message = "A hora de fim é obrigatória")
  LocalTime horaFim,

  @NotNull(message = "O status de execução é obrigatório")
  StatusExecucao statusExecucao
) {}