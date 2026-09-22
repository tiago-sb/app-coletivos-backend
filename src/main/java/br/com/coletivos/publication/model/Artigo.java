package br.com.coletivos.publication.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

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