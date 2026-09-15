package br.com.coletivos.event.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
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
@Table(name = "debate")
@PrimaryKeyJoinColumn(name = "evento_id")
public class Debate extends Event {
  @OneToMany(mappedBy = "debate", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Debatente> debatentes;
}
