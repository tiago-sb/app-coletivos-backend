package br.com.coletivos.group.model;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "grupo")
public class Grupo {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "coletivo_id", nullable = false)
  private Coletivo coletivo;

  @Column(nullable = false)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}
