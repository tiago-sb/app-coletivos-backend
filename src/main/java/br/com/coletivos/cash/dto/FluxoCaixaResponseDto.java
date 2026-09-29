package br.com.coletivos.cash.dto;

import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.common.model.CategoriaMovimentacao;

import br.com.coletivos.common.model.StatusAtivoInativo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public record FluxoCaixaResponseDto(
  UUID id,
  UUID coletivoId,
  UUID membroResponsavelId,
  String nomeMembroResponsavel,
  TipoMovimentacao tipo,
  CategoriaMovimentacao categoria,
  String descricao,
  BigDecimal valor,
  LocalDate dataMovimentacao,
  StatusAtivoInativo statusAtivoInativo,
  List<FluxoCaixaComprovanteResponseDto> comprovantes
) {}

