package br.com.coletivos.member.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

import br.com.coletivos.common.model.StatusAtivoInativo;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "membros")
public class Membro {

  @Id
  @Column(name = "membro_id", updatable = false, nullable = false)
  private UUID membroId;

  @Column(nullable = false)
  private String nome;

  @Column(unique = true, nullable = false)
  private String matricula;

  @Column(unique = true, nullable = false, length = 11)
  private String cpf;

  @Column(unique = true, nullable = false)
  private String email;

  @Column(nullable = false)
  private String senha;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}