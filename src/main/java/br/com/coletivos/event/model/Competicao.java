package br.com.coletivos.event.model;

import br.com.coletivos.common.model.TipoCompeticao;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data 
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
@Entity 
@Table(name = "competicao")
@PrimaryKeyJoinColumn(name = "evento_id")
public class Competicao extends Event {
  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_competicao")
  private TipoCompeticao tipoCompeticao;

  @OneToOne(mappedBy = "competicao", cascade = CascadeType.ALL, orphanRemoval = true)
  private Ranking ranking;
}
