package br.com.coletivos.publication.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Table(name = "ata")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Ata extends Publicacao {
  @Column(name = "data")
  private LocalDate data;

  @Column(name = "hora_inicio")
  private LocalTime horaInicio;

  @Column(name = "hora_fim")
  private LocalTime horaFim;
}