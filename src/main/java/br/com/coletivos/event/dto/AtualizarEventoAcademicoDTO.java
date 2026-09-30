package br.com.coletivos.event.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

public record AtualizarEventoAcademicoDTO (
  @NotNull(message = "O ID do evento é obrigatório para realizar a alteração.")
  UUID id,

  @NotBlank(message = "O nome do evento não pode ser vazio.")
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

  @Positive(message = "A edição deve ser um número maior que zero.")
  Integer edicao,

  @Size(max = 20, message = "A sigla deve ter no máximo 20 caracteres.")
  String sigla,

  String instituicaoOrganizadora,

  LocalDate dataLimiteSubmissao,

  @Digits(integer = 8, fraction = 2, message = "Formato de taxa inválido.")
  BigDecimal taxaInscricao
) {}