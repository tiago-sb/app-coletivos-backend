package br.com.coletivos.publication.model;

import br.com.coletivos.common.model.CategoriaPublicacao;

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

@Data 
@EqualsAndHashCode (callSuper = true)
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
@Entity 
@Table(name = "blog")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Blog extends Publicacao {
  @Column(name = "resumo", length = 300)
  private String resumo;

  @Column(name = "imagem_capa_url", length = 500)
  private String imagemCapaUrl;

  @Enumerated(EnumType.STRING)
  @Column(name = "categoria", length = 50)
  private CategoriaPublicacao categoria;

  @Builder.Default
  @Column(name = "permitir_comentarios", nullable = false)
  private Boolean permitirComentarios = true;
}
