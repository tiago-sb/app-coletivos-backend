package br.com.coletivos.member.dto;

import java.util.UUID;
import br.com.coletivos.common.model.StatusAtivoInativo;

public record MembroResponseDto(
  UUID membroId,
  String nome,
  String matricula,
  String cpf,
  String email,
  StatusAtivoInativo statusAtivoInativo
) {}