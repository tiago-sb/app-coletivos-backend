package br.com.coletivos.term.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import java.time.LocalDate;
import java.util.UUID;

public record VigenciaDto(
  UUID vinculoId,
  UUID papelId,
  LocalDate dataInicio,
  LocalDate dataFim,
  StatusAtivoInativo statusAtivoInativo
) {}