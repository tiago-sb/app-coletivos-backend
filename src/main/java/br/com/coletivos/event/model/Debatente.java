package br.com.coletivos.event.model;

import java.util.UUID;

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
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
@Entity 
@Table(name = "debatente")
public class Debatente {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "debate_id", nullable = false)
  private Debate debate;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id")
  private Membro membro;

  @Column(name = "nome_debatente_externo")
  private String nomeDebatenteExterno;
}
