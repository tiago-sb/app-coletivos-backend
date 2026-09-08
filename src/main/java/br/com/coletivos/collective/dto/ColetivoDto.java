package br.com.coletivos.collective.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import java.time.LocalDate;

public record ColetivoDto(
  String nome,
  String descricao,
  LocalDate dataInicio,
  LocalDate dataFim,
  StatusAtivoInativo statusAtivoInativo
) {}
