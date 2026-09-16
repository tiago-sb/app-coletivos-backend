package br.com.coletivos.publication.model;

import jakarta.persistence.*;
import lombok.*;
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