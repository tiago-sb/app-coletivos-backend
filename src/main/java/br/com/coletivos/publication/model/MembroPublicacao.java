package br.com.coletivos.publication.model;

import java.io.Serializable;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import br.com.coletivos.member.model.Membro;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
@Entity 
@Table(name = "membro_publicacao")
public class MembroPublicacao {
  @Builder.Default
  @EmbeddedId
  private MembroPublicacaoId id = new MembroPublicacaoId();

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("membroId")
  @JoinColumn(name = "membro_id")
  private Membro membro;

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("publicacaoId")
  @JoinColumn(name = "publicacao_id")
  private Publicacao publicacao;

  @Column(name = "funcao_autor")
  private String funcaoAutor;

  @Data
  @NoArgsConstructor
  @AllArgsConstructor
  @Embeddable
  public static class MembroPublicacaoId implements Serializable {
    @Column(name = "membro_id")
    private UUID membroId;

    @Column(name = "publicacao_id")
    private UUID publicacaoId;
  }
}
