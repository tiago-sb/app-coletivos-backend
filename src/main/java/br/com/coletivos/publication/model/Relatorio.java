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
@Table(name = "relatorio")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Relatorio extends Publicacao {
  @Column(columnDefinition = "TEXT")
  private String descricao;
}