package br.com.coletivos.palette.model;

import br.com.coletivos.member.model.Membro;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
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
@Table(name = "membro_paleta")
public class PaletteMember {
  @EmbeddedId
  private PaletteMemberId id = new PaletteMemberId();

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("membroId")
  @JoinColumn(name = "membro_id", nullable = false)
  private Membro membro;

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("paletaId")
  @JoinColumn(name = "paleta_id", nullable = false)
  private Palette paleta;
}
