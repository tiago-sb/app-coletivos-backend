package br.com.coletivos.affiliation.dto;

import java.time.LocalDate;
import java.util.UUID;
import br.com.coletivos.common.model.StatusAtivoInativo;

public record FiliacaoResponseDto(
  UUID id,
  UUID membroId,
  String nomeMembro,
  UUID coletivoId,
  String nomeColetivo,
  LocalDate dataEntrada,
  LocalDate dataSaida,
  StatusAtivoInativo statusAtivoInativo
) {}