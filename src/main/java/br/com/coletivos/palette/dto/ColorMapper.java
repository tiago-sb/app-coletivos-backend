package br.com.coletivos.palette.dto;

import br.com.coletivos.palette.model.Color;

public class ColorMapper {
  public static Color toEntity(ColorRequestDto dto) {
    if (dto == null) return null;
    return Color.builder()
      .nome(dto.getNome())
      .hex(dto.getHex())
      .build();
  }

  public static ColorResponseDto toDto(Color entity) {
    if (entity == null) return null;
    return ColorResponseDto.builder()
      .id(entity.getId())
      .nome(entity.getNome())
      .hex(entity.getHex())
      .paletaId(entity.getPaleta() != null ? entity.getPaleta().getId() : null)
      .build();
  }
}
