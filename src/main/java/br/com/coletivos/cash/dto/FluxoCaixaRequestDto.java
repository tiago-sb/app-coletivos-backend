package br.com.coletivos.cash.dto;

import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.common.model.CategoriaMovimentacao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FluxoCaixaRequestDto(
  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId,

  @NotNull(message = "O ID do membro responsável é obrigatório")
  UUID membroResponsavelId,

  @NotNull(message = "O tipo de movimentação é obrigatório")
  TipoMovimentacao tipo,

  @NotBlank(message = "A categoria é obrigatória")
  CategoriaMovimentacao categoria,

  String descricao,

  @NotNull(message = "O valor é obrigatório")
  @Positive(message = "O valor deve ser maior que zero")
  BigDecimal valor,

  @NotNull(message = "A data da movimentação é obrigatória")
  LocalDate dataMovimentacao,

  List<String> urlComprovantes
) {}