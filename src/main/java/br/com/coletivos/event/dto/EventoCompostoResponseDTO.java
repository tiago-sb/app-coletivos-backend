package br.com.coletivos.event.dto;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public record EventoCompostoResponseDTO(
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
  long totalInscritos,
  VisibilidadePublico visibilidadePublico,
  StatusExecucao statusExecucao,
  Boolean permiteInscricaoAvulsa,
  List<SubeventoResponseDTO> subeventos
) {}