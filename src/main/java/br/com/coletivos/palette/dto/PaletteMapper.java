package br.com.coletivos.palette.dto;

import br.com.coletivos.palette.model.Palette;

public class PaletteMapper {

  public static Palette toEntity(PaletteRequestDto dto) {
    if (dto == null) return null;
    
    return Palette.builder()
      .nome(dto.getNome())
      .descricao(dto.getDescricao())
      .visibilidadePublico(dto.getVisibilidadePublico())
      .build();
  }

  public static PaletteResponseDto toDto(Palette entity) {
    if (entity == null) return null;
    
    return PaletteResponseDto.builder()
      .id(entity.getId())
      .nome(entity.getNome())
      .descricao(entity.getDescricao())
      .visibilidadePublico(entity.getVisibilidadePublico())
      .build();
  }
}
