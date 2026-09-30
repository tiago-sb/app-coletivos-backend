package br.com.coletivos.event.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

public record CriarEventoAcademicoDTO(
  @NotBlank(message = "O nome do evento é obrigatório.")
  String nome,

  String descricao,

  String localizacao,

  @NotNull(message = "A data de início é obrigatória.")
  @FutureOrPresent(message = "A data de início não pode ser no passado.")
  LocalDate dataInicio,

  @NotNull(message = "A data de fim é obrigatória.")
  LocalDate dataFim,

  LocalTime horaInicio,

  LocalTime horaFim,

  String linkExterno,

  @PositiveOrZero(message = "A quantidade de inscrições deve ser zero ou maior.")
  Integer quantidadeInscricoes,

  @NotBlank(message = "A visibilidade do público é obrigatória.")
  VisibilidadePublico visibilidadePublico,

  @NotBlank(message = "O status de execução é obrigatório.")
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

  @Digits(integer = 8, fraction = 2, message = "Formato de taxa inválido. Use até 8 dígitos inteiros e 2 decimais.")
  BigDecimal taxaInscricao
) {}