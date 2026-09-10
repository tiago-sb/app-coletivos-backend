package br.com.coletivos.affiliation.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import java.time.LocalDate;
import java.util.UUID;

public record FiliacaoDto(
  UUID membroId,
  UUID coletivoId,
  LocalDate dataEntrada,
  LocalDate dataSaida,
  StatusAtivoInativo statusAtivoInativo
) {}