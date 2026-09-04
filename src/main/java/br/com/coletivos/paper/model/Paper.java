package br.com.coletivos.paper.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "papeis")
public class Paper {
  @Id
  @Column(name = "papel_id", updatable = false, nullable = false)
  private UUID id;

  @Column(nullable = false)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;
}
