package br.com.coletivos.event.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CriarDebateDto {
  @NotBlank
  private String nome;
  private String descricao;
  private String localizacao;
  private LocalDate dataInicio;
  private LocalDate dataFim;
  private LocalTime horaInicio;
  private LocalTime horaFim;
  private String linkExterno;
  private Integer quantidadeInscricoes;
  private VisibilidadePublico visibilidadePublico;
  private StatusExecucao statusExecucao;
  private UUID grupoOrigemId;
  private UUID papelOrigemId;
  private UUID grupoAlvoId;
  private UUID papelAlvoId;
  private List<DebatenteDto> debatentes;
}