package br.com.coletivos.event.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EventoSubeventoId implements Serializable {
  @Column(name = "evento_composto_id")
  private UUID eventoCompostoId;

  @Column(name = "subevento_id")
  private UUID subeventoId;
}