package br.com.coletivos.term.model;

import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.paper.model.Paper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "vigencia")
public class Vigencia {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "vinculo_id", nullable = false)
  private Vinculo vinculo;
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "papel_id", nullable = false)
  private Paper papel;

  @Column(name = "data_inicio", nullable = false)
  private LocalDate dataInicio;

  @Column(name = "data_fim")
  private LocalDate dataFim;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo = StatusAtivoInativo.ATIVO;
}
