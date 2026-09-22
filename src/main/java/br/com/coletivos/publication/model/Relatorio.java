package br.com.coletivos.publication.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data 
@EqualsAndHashCode (callSuper = true)
@NoArgsConstructor 
@AllArgsConstructor 
@SuperBuilder
@Entity 
@Table(name = "relatorio")
@PrimaryKeyJoinColumn(name = "publicacao_id")
public class Relatorio extends Publicacao {
  @Column(columnDefinition = "TEXT")
  private String descricao;
}