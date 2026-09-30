package br.com.coletivos.event.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record InscricaoResponseDTO(
  UUID inscricaoId,
  UUID eventoId,
  String nomeEvento,
  String tipoParticipante, // "MEMBRO" ou "EXTERNO"
  UUID membroId,
  UUID inscreveId,
  String nomeParticipante,
  String cpfParticipante,
  LocalDateTime dataInscricao
) {}