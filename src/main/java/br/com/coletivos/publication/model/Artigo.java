package br.com.coletivos.publication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "artigo")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Artigo extends Publicacao {
  @Column(columnDefinition = "TEXT")
  private String resumo;

  @OneToMany(mappedBy = "artigo", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ArtigoOrientador> orientadores;
}