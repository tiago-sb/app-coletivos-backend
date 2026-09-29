package br.com.coletivos.publication.model;

import br.com.coletivos.common.model.StatusAtivoInativo;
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

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "publicacao_comentario")
public class Comentario {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "publicacao_id", nullable = false)
  private Publicacao publicacao;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "membro_id")
  private Membro membro;

  @Column(name = "nome_autor_anonimo")
  private String nomeAutorAnonimo;

  @Column(name = "email_autor_anonimo")
  private String emailAutorAnonimo;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String texto;

  @Column(name = "data_comentario", nullable = false)
  private LocalDateTime dataComentario = LocalDateTime.now();

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo = StatusAtivoInativo.ATIVO;
}
