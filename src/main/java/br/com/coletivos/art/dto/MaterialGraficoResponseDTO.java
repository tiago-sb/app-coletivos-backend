package br.com.coletivos.art.dto;

import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.common.model.StatusAtivoInativo;

import java.time.LocalDateTime;
import java.util.UUID;

public record MaterialGraficoResponseDTO(

  UUID id,

  UUID coletivoId,

  String coletivoNome,

  UUID eventoId,

  String eventoNome,

  UUID publicacaoId,

  String publicacaoTitulo,

  UUID designerResponsavelId,

  String designerResponsavelNome,

  String titulo,

  String descricao,

  TipoMaterialGrafico tipoMaterial,

  String formato,

  String urlArquivo,

  String urlArquivoFonte,

  StatusAtivoInativo statusAtivoInativo,

  LocalDateTime dataCriacao
) {}