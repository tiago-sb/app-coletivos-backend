package br.com.coletivos.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import br.com.coletivos.common.model.StatusAtivoInativo;

public record AtualizarMembroDto(
  @NotBlank String nome,
  @NotBlank String matricula,
  @NotBlank String cpf,
  @NotBlank @Email String email,
  String senha, // Opcional (se vier vazia/nula, não altera)
  StatusAtivoInativo statusAtivoInativo
) {}
