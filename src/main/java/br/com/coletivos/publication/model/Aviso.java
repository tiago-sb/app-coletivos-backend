package br.com.coletivos.publication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import br.com.coletivos.common.model.PrioridadeAviso;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "aviso")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Aviso extends Publicacao {
  @Column(name = "data_expiracao")
  private LocalDateTime dataExpiracao;

  @Builder.Default
  @Enumerated(EnumType.STRING)
  @Column(name = "prioridade", nullable = false)
  private PrioridadeAviso prioridade = PrioridadeAviso.NORMAL;

  @Builder.Default
  @Column(name = "fixado", nullable = false)
  private Boolean fixado = false;
}