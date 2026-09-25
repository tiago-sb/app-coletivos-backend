package br.com.coletivos.palette.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import br.com.coletivos.common.model.VisibilidadePublico;

@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class PaletteResponseDto {
  private UUID id;
  private String nome;
  private String descricao;
  private VisibilidadePublico visibilidadePublico;
}