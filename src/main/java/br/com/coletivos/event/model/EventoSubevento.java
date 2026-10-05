package br.com.coletivos.event.model;

import jakarta.persistence.Column;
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

@Data
@NoArgsConstructor 
@AllArgsConstructor
@Builder
@Entity
@Table(name = "evento_subevento")
public class EventoSubevento {
  @Builder.Default
  @EmbeddedId
  private EventoSubeventoId id = new EventoSubeventoId();

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("eventoCompostoId")
  @JoinColumn(name = "evento_composto_id", nullable = false)
  private EventoComposto eventoComposto;

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("subeventoId")
  @JoinColumn(name = "subevento_id", nullable = false)
  private Event subevento;

  @Column(name = "ordem")
  private Integer ordem;
}