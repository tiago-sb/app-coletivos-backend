package br.com.coletivos.bond.model;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.member.model.Membro;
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
@Table(name = "vinculo")
public class Vinculo {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id", nullable = false)
  private Membro membro;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "grupo_id", nullable = false)
  private Grupo grupo;

  @Column(name = "data_inicio")
  private LocalDate dataInicio;

  @Column(name = "data_fim")
  private LocalDate dataFim;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}
