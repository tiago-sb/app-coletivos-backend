package br.com.coletivos.enrollment.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record InscricaoResponseDTO(
  UUID inscricaoId,
  UUID eventoId,
  String nomeEvento,
  String tipoInscricao, // "MEMBRO" ou "EXTERNO"
  UUID membroId,
  UUID inscreveId,
  String nomeParticipante,
  String cpfParticipante,
  LocalDateTime dataInscricao
){}