package br.com.coletivos.publication.model;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.TipoPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "publicacao")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_publicacao", discriminatorType = DiscriminatorType.STRING)
public abstract class Publicacao {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "evento_id")
  private Event evento;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "coletivo_id", nullable = false)
  private Coletivo coletivo;

  @Column(nullable = false)
  private String titulo;

  @Column(columnDefinition = "TEXT")
  private String conteudo;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_publicacao", insertable = false, updatable = false)
  private TipoPublicacao tipoPublicacao;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_publicacao")
  private StatusPublicacao statusPublicacao;

  @Enumerated(EnumType.STRING)
  @Column(name = "visibilidade_publico")
  private VisibilidadePublico visibilidadePublico;
}