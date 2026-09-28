package br.com.coletivos.enrollment.model;

import br.com.coletivos.event.model.Event;
import br.com.coletivos.member.model.Membro;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity 
@Table(name = "inscricoes")
public class Inscricao {

  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "inscricao_id", updatable = false, nullable = false)
  private UUID inscricaoId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "evento_id", nullable = false)
  private Event evento;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id")
  private Membro membro;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "inscreve_id")
  private Inscreve inscreve;

  @Column(name = "data_inscricao", nullable = false)
  private LocalDateTime dataInscricao;
}