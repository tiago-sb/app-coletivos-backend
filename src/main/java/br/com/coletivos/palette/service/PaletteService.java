package br.com.coletivos.palette.service;

import br.com.coletivos.palette.model.Palette;
import br.com.coletivos.palette.repository.PaletteMemberRepository;
import br.com.coletivos.palette.repository.PaletteRepository;
import br.com.coletivos.palette.dto.PaletteRequestDto;
import br.com.coletivos.palette.dto.PaletteResponseDto;
import br.com.coletivos.palette.dto.PaletteMapper;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service 
public class PaletteService {
  private final PaletteRepository paletteRepository;
  private final PaletteMemberRepository paletteMemberRepository;

  public PaletteService(PaletteRepository paletteRepository, PaletteMemberRepository paletteMemberRepository){
    this.paletteRepository = paletteRepository;
    this.paletteMemberRepository = paletteMemberRepository;
  }

  @Transactional
  public PaletteResponseDto criar(PaletteRequestDto dto) {
    Palette palette = PaletteMapper.toEntity(dto);
    Palette novaPaleta = paletteRepository.save(palette);
    
    return PaletteMapper.toDto(novaPaleta);
  }

  @Transactional
  public PaletteResponseDto alterar(UUID id, PaletteRequestDto dto) {
    Palette palette = buscarEntidadePorId(id);
    palette.setNome(dto.getNome());
    palette.setDescricao(dto.getDescricao());
    palette.setVisibilidadePublico(dto.getVisibilidadePublico());
    Palette paletaAtualizada = paletteRepository.save(palette);
    
    return PaletteMapper.toDto(paletaAtualizada);
  }

  @Transactional(readOnly = true)
  public Page<PaletteResponseDto> buscarTodas(Pageable pageable) {
    return paletteRepository.findAll(pageable)
      .map(PaletteMapper::toDto);
  }

  @Transactional(readOnly = true)
  public PaletteResponseDto buscarPorId(UUID id) {
    return PaletteMapper.toDto(buscarEntidadePorId(id));
  }

  @Transactional(readOnly = true)
  public Palette buscarEntidadePorId(UUID id) {
    return paletteRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Paleta não encontrada com o ID: " + id));
  }

  @Transactional(readOnly = true)
  public Page<PaletteResponseDto> buscarPorMembro(UUID membroId, Pageable pageable) {
    return paletteMemberRepository.findByMembroMembroId(membroId, pageable)
      .map(membroPaleta -> PaletteMapper.toDto(membroPaleta.getPaleta()));
  }
}
