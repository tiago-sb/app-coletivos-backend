package br.com.coletivos.publication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Table(name = "foto")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Foto extends Publicacao {
  @Column(name = "legenda")
  private String legenda;

  @Builder.Default
  @Column(name = "curtidas", columnDefinition = "integer default 0")
  private Integer curtidas = 0;

  @Column(name = "localizacao")
  private String localizacao;
}