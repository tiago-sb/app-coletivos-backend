package br.com.coletivos.palette.service;

import br.com.coletivos.palette.model.Color;
import br.com.coletivos.palette.model.Palette;
import br.com.coletivos.palette.repository.ColorRepository;
import br.com.coletivos.palette.dto.ColorRequestDto;
import br.com.coletivos.palette.dto.ColorResponseDto;
import br.com.coletivos.palette.dto.ColorMapper;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service 
public class ColorService {
  private final ColorRepository colorRepository;
  private final PaletteService paletteService;  

  public ColorService(ColorRepository colorRepository, PaletteService paletteService){
    this.colorRepository = colorRepository;
    this.paletteService = paletteService;
  }

  @Transactional
  public ColorResponseDto criar(UUID paletaId, ColorRequestDto dto) {
    Palette paleta = null;
    if (paletaId != null) {
      paleta = paletteService.buscarEntidadePorId(paletaId);
    }

    Color color = ColorMapper.toEntity(dto);
    color.setPaleta(paleta);

    Color novaCor = colorRepository.save(color);
    return ColorMapper.toDto(novaCor);
  }

  @Transactional
  public ColorResponseDto alterar(UUID colorId, ColorRequestDto dto) {
    Color color = buscarEntidadePorId(colorId);
    color.setNome(dto.getNome());
    color.setHex(dto.getHex());
    Color corAtualizada = colorRepository.save(color);
    return ColorMapper.toDto(corAtualizada);
  }

  @Transactional(readOnly = true)
  public ColorResponseDto buscarPorId(UUID id) {
    return ColorMapper.toDto(buscarEntidadePorId(id));
  }

  @Transactional(readOnly = true)
  public Color buscarEntidadePorId(UUID id) {
    return colorRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Cor não encontrada com o ID: " + id));
  }

  @Transactional(readOnly = true)
  public List<ColorResponseDto> buscarPorPaleta(UUID paletaId) {
    return colorRepository.findByPaletaId(paletaId).stream()
      .map(ColorMapper::toDto)
      .toList();
  }
}
