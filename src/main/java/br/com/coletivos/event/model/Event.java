package br.com.coletivos.event.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.paper.model.Paper;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
@Entity 
@Table(name = "evento")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_evento", discriminatorType = DiscriminatorType.STRING)
public abstract class Event {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(nullable = false)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  private String localizacao;

  @Column(name = "data_inicio")
  private LocalDate dataInicio;

  @Column(name = "data_fim")
  private LocalDate dataFim;

  @Column(name = "hora_inicio")
  private LocalTime horaInicio;

  @Column(name = "hora_fim")
  private LocalTime horaFim;

  @Column(name = "link_externo")
  private String linkExterno;

  @Column(name = "quantidade_inscricoes")
  private Integer quantidadeInscricoes;

  @Enumerated(EnumType.STRING)
  @Column(name = "visibilidade_publico")
  private VisibilidadePublico visibilidadePublico;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_execucao")
  private StatusExecucao statusExecucao;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "grupo_origem_id")
  private Grupo grupoOrigem;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "papel_origem_id")
  private Paper papelOrigem;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "grupo_alvo_id")
  private Grupo grupoAlvo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "papel_alvo_id")
  private Paper papelAlvo;
}