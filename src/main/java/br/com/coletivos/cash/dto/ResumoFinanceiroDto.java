package br.com.coletivos.cash.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ResumoFinanceiroDto(
  UUID coletivoId,
  BigDecimal totalEntradas,
  BigDecimal totalSaidas,
  BigDecimal saldoAtual
) {}