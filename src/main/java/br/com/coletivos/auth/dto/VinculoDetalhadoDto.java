package br.com.coletivos.auth.dto;

import java.util.List;
import java.util.UUID;

public record VinculoDetalhadoDto(
  UUID vinculoId,
  UUID grupoId,
  String nomeGrupo,
  UUID coletivoId,
  String nomeColetivo,
  List<String> papeis,
  List<String> permissoes
) {}