package br.com.coletivos.timeline.model;

import br.com.coletivos.common.model.StatusAtivoInativo;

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
import java.util.UUID;

@Data 
@NoArgsConstructor
@AllArgsConstructor 
@Entity 
@Table(name = "historia")
public class Historia {
  @Id 
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "linha_temporal_id", nullable = false)
  private LinhaTemporal linhaTemporal;

  @Column(nullable = false) 
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  @Column(name = "data_historia", nullable = false)
  private LocalDate dataHistoria;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;
}