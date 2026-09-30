package br.com.coletivos.event.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

public record SubeventoResponseDTO(
  UUID id,
  String nome,
  String descricao,
  LocalDate dataInicio,
  LocalDate dataFim,
  LocalTime horaInicio,
  LocalTime horaFim,
  Integer vagasMaximas,
  Integer ordem
) {}