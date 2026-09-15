package br.com.coletivos.event.model;

import br.com.coletivos.common.model.PublicoAcaoSocial;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import lombok.experimental.SuperBuilder;

@Data 
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder 
@Entity 
@Table(name = "acao_social")
@PrimaryKeyJoinColumn(name = "evento_id")
public class AcaoSocial extends Event {
  @Enumerated(EnumType.STRING)
  @Column(name = "publico_alvo")
  private PublicoAcaoSocial publicoAlvo;
}
