package br.com.coletivos.publication.model;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.event.model.Event;
import br.com.coletivos.collective.model.Coletivo;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;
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

  @Builder.Default
  @OneToMany(mappedBy = "publicacao", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<MembroPublicacao> autores = new ArrayList<>();

  @Enumerated(EnumType.STRING)
  @Column(name = "status_publicacao")
  private StatusPublicacao statusPublicacao;

  @Enumerated(EnumType.STRING)
  @Column(name = "visibilidade_publico")
  private VisibilidadePublico visibilidadePublico;
}