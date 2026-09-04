package br.com.coletivos.permission.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "permissoes")
public class Permissao {
  @Id
  @Column(name = "permissao_id", updatable = false, nullable = false)
  private UUID id;

  @Column(nullable = false, unique = true)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;  
}
