package br.com.coletivos.event.model;

import java.math.BigDecimal;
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
@Table(name = "item_ranking")
public class ItemRanking {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ranking_id", nullable = false)
  private Ranking ranking;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id", nullable = false)
  private Membro membro;

  @Column(nullable = false)
  private Integer posicao;

  @Column(precision = 10, scale = 2)
  private BigDecimal pontuacao; 
}
