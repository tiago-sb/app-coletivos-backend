package br.com.coletivos.event.model;

import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.ItemRanking;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name = "ranking")
public class Ranking {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "competicao_id", nullable = false)
  private Competicao competicao;

  @OneToMany(mappedBy = "ranking", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ItemRanking> itens;
}
