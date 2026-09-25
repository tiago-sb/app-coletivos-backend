package br.com.coletivos.palette.model;

import java.io.Serializable;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Embeddable 
public class PaletteMemberId implements Serializable {
  @Column(name = "membro_id")
  private UUID membroId;

  @Column(name = "paleta_id")
  private UUID paletaId;
}
