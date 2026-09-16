package br.com.coletivos.publication.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "artigo_orientador")
public class ArtigoOrientador {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "artigo_id", nullable = false)
  private Artigo artigo;

  @Column(name = "nome_orientador", nullable = false)
  private String nomeOrientador;
}