package br.com.coletivos.palette.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import br.com.coletivos.common.model.VisibilidadePublico;

@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class PaletteRequestDto {

  @NotBlank(message = "O nome da paleta é obrigatório")
  private String nome;

  private String descricao;

  @NotNull(message = "A visibilidade pública é obrigatória")
  private VisibilidadePublico visibilidadePublico;
}