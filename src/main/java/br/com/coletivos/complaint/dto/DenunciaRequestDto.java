package br.com.coletivos.complaint.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record DenunciaRequestDto(
  @NotBlank(message = "O título da denúncia é obrigatório")
  String titulo,

  @NotBlank(message = "O conteúdo/descrição da denúncia é obrigatório")
  String conteudo,

  List<String> urlImages
) {}