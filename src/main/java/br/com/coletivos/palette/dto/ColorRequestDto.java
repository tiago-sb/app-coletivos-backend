package br.com.coletivos.palette.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor 
public class ColorRequestDto {

  @NotBlank(message = "O nome da cor é obrigatório")
  private String nome;

  @NotBlank(message = "O código HEX é obrigatório")
  @Pattern(
    regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$",
    message = "O código HEX deve ter um formato válido (ex: #FFFFFF ou #FFF)"
  )
  private String hex;
}