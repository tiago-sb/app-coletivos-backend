package br.com.coletivos.palette.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class ColorResponseDto {

  private UUID id;
  private String nome;
  private String hex;
  private UUID paletaId;
}