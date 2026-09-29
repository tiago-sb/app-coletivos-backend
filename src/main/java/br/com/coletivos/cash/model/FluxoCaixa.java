package br.com.coletivos.cash.model;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.common.model.CategoriaMovimentacao;

import br.com.coletivos.member.model.Membro;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data 
@NoArgsConstructor
@AllArgsConstructor 
@Entity 
@Table(name = "fluxo_caixa")
public class FluxoCaixa {

  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "coletivo_id", nullable = false)
  private Coletivo coletivo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_responsavel_id", nullable = false)
  private Membro membroResponsavel;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private TipoMovimentacao tipo;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 100)
  private CategoriaMovimentacao categoria;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  @Column(nullable = false, precision = 15, scale = 2)
  private BigDecimal valor;

  @Column(name = "data_movimentacao", nullable = false)
  private LocalDate dataMovimentacao;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}