package br.com.coletivos.event.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import br.com.coletivos.common.model.UnidadeProponente;

@Data 
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor 
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "evento_extensao")
@PrimaryKeyJoinColumn(name = "evento_id")
public class EventoExtensao extends Event {
  @Column(name = "carga_horaria", nullable = false)
  private Integer cargaHoraria;

  @Enumerated(EnumType.STRING)
  @Column(name = "unidade_proponente", length = 150)
  private UnidadeProponente unidadeProponente;
}