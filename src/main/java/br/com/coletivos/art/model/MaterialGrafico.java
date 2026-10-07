package br.com.coletivos.art.model;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.event.model.Event;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.publication.model.Publicacao;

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
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "material_grafico")
public class MaterialGrafico {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "coletivo_id", nullable = false)
  private Coletivo coletivo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "evento_id")
  private Event evento;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "publicacao_id")
  private Publicacao publicacao;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "designer_responsavel_id")
  private Membro designerResponsavel;

  @Column(name = "titulo", nullable = false)
  private String titulo;

  @Column(name = "descricao", columnDefinition = "TEXT")
  private String descricao;

  @Enumerated(EnumType.STRING)
  @Column(name = "tipo_material", nullable = false)
  private TipoMaterialGrafico tipoMaterial;

  @Column(name = "formato", length = 30)
  private String formato;

  @Column(name = "url_arquivo", nullable = false, length = 500)
  private String urlArquivo;

  @Column(name = "url_arquivo_fonte", length = 500)
  private String urlArquivoFonte;

  @Enumerated(EnumType.STRING)
  @Column(name = "status_ativo_inativo", nullable = false)
  private StatusAtivoInativo statusAtivoInativo;

  @Builder.Default
  @Column(name = "data_criacao", nullable = false, updatable = false)
  private LocalDateTime dataCriacao = LocalDateTime.now();
}