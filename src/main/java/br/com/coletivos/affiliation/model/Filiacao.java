package br.com.coletivos.affiliation.model;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;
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
@Table(name = "filiacao")
public class Filiacao {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id", nullable = false)
  private Membro membro;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "coletivo_id", nullable = false)
  private Coletivo coletivo;

  @Column(name = "data_entrada")
  private LocalDate dataEntrada;

  @Column(name = "data_saida")
  private LocalDate dataSaida;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}
