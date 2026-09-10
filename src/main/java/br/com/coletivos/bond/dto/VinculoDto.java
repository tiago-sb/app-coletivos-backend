package br.com.coletivos.bond.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import java.time.LocalDate;
import java.util.UUID;

public record VinculoDto(
  UUID membroId,
  UUID grupoId,
  LocalDate dataInicio,
  LocalDate dataFim,
  StatusAtivoInativo statusAtivoInativo
) {}