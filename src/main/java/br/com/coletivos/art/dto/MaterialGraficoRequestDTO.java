package br.com.coletivos.art.dto;

import br.com.coletivos.common.model.TipoMaterialGrafico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record MaterialGraficoRequestDTO(
  @NotNull(message = "O ID do coletivo é obrigatório")
  UUID coletivoId,

  UUID eventoId,

  UUID publicacaoId,
  
  UUID designerResponsavelId,

  @NotBlank(message = "O título do material é obrigatório")
  String titulo,

  String descricao,

  @NotNull(message = "O tipo do material é obrigatório")
  TipoMaterialGrafico tipoMaterial,

  String formato,

  @NotBlank(message = "A URL do arquivo é obrigatória")
  String urlArquivo,

  String urlArquivoFonte
) {}