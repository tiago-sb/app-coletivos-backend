package br.com.coletivos.event.dto;

import java.util.UUID;

public record DebatenteDto(
  UUID membroId,
  String nomeDebatenteExterno
) {}