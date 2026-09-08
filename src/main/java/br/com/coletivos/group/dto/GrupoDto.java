package br.com.coletivos.group.dto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import java.util.UUID;

public record GrupoDto(
  UUID coletivoId,
  String nome,
  String descricao,
  StatusAtivoInativo statusAtivoInativo
) {}
