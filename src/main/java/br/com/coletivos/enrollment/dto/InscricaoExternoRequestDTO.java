package br.com.coletivos.enrollment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.UUID;

public record InscricaoExternoRequestDTO(
  @NotNull(message = "O ID do evento é obrigatório")
  UUID eventoId,

  @NotBlank(message = "O nome é obrigatório")
  String nome,

  String matricula,

  @NotBlank(message = "O CPF é obrigatório")
  @Pattern(regexp = "\\d{11}|\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF inválido")
  String cpf
) {}