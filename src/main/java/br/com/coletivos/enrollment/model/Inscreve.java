package br.com.coletivos.enrollment.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "inscreve")
public class Inscreve {

  @Id
  @Column(name = "inscreve_id", updatable = false, nullable = false)
  private UUID inscreveId;

  @Column(nullable = false)
  private String nome;

  @Column
  private String matricula;

  @Column(unique = true, nullable = false, length = 14)
  private String cpf;
}