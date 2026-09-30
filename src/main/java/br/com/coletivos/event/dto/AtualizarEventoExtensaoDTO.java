package br.com.coletivos.event.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.UnidadeProponente;


public record AtualizarEventoExtensaoDTO(
  @NotBlank (message = "O nome do evento não pode ser vazio.")
  String nome,

  String descricao,

  String localizacao,

  LocalDate dataInicio,

  LocalDate dataFim,

  LocalTime horaInicio,

  LocalTime horaFim,

  String linkExterno,

  @PositiveOrZero(message = "A quantidade de inscrições deve ser zero ou maior.")
  Integer quantidadeInscricoes,

  VisibilidadePublico visibilidadePublico,

  StatusExecucao statusExecucao,

  UUID grupoOrigemId,
  UUID papelOrigemId,
  UUID grupoAlvoId,
  UUID papelAlvoId,

  @NotNull(message = "A carga horária é obrigatória.")
  @Positive(message = "A carga horária deve ser maior que zero.")
  Integer cargaHoraria,

  UnidadeProponente unidadeProponente
) {}