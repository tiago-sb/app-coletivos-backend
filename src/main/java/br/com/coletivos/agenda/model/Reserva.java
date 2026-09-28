package br.com.coletivos.agenda.model;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.event.model.Event;
import br.com.coletivos.member.model.Membro;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity 
@Table(name = "reserva")
public class Reserva {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn (name = "agenda_id", nullable = false)
  private Agenda agenda;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "evento_id")
  private Event evento;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id", nullable = false)
  private Membro membro;

  @Column(nullable = false)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  @Column(name = "data_inicio", nullable = false)
  private LocalDate dataInicio;

  @Column(name = "data_fim", nullable = false)
  private LocalDate dataFim;

  @Column(name = "hora_inicio", nullable = false)
  private LocalTime horaInicio;

  @Column(name = "hora_fim", nullable = false)
  private LocalTime horaFim;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_execucao", nullable = false)
  private StatusExecucao statusExecucao;
}