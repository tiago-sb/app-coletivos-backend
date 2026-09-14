package br.com.coletivos.auth.dto;

import java.util.UUID;
import java.util.List;

public record MembroLogadoDto(
  UUID id,
  String nome,
  String email,
  String matricula,
  List<FiliacaoResumoDto> filiacoes,
  List<VinculoDetalhadoDto> vinculos
) {}