package br.com.coletivos.event.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "evento_composto")
@PrimaryKeyJoinColumn(name = "evento_id")
public class EventoComposto extends Event {
  @Builder.Default
  @Column(name = "permite_inscricao_avulsa", nullable = false)
  private Boolean permiteInscricaoAvulsa = true;

  @Builder.Default
  @OneToMany(mappedBy = "eventoComposto", cascade = CascadeType.ALL, orphanRemoval = true)
  @OrderBy("ordem ASC")
  private List<EventoSubevento> subeventos = new ArrayList<>();
}
