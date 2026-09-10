package br.com.coletivos.auth.dto;

public record TokenResponseDto(
  String accessToken, 
  String refreshToken, 
  String tipo,
  MembroLogadoDto membro
) {
}