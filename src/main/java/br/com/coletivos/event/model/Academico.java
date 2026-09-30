package br.com.coletivos.event.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "evento_academico")
@PrimaryKeyJoinColumn(name = "evento_id")
public class Academico extends Event {
  @Column(name = "edicao")
  private Integer edicao;

  @Column(name = "sigla", length = 20)
  private String sigla;

  @Column(name = "instituicao_organizadora")
  private String instituicaoOrganizadora;

  @Column(name = "data_limite_submissao")
  private java.time.LocalDate dataLimiteSubmissao;

  @Column(name = "taxa_inscricao", precision = 10, scale = 2)
  private java.math.BigDecimal taxaInscricao;
}