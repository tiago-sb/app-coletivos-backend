package br.com.coletivos.event.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

public record EventResponseDto (
  UUID id,
  String nome,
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
  String tipoEvento
){}