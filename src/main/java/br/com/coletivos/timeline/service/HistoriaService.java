package br.com.coletivos.timeline.service;

import br.com.coletivos.common.model.StatusAtivoInativo;

import br.com.coletivos.timeline.dto.HistoriaRequestDto;
import br.com.coletivos.timeline.dto.HistoriaResponseDto;

import br.com.coletivos.timeline.model.Historia;

import br.com.coletivos.timeline.repository.HistoriaRepository;
import br.com.coletivos.timeline.repository.LinhaTemporalRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class HistoriaService {
  private final HistoriaRepository historiaRepository;
  private final LinhaTemporalRepository linhaTemporalRepository;

  public HistoriaService(
      HistoriaRepository historiaRepository,
      LinhaTemporalRepository linhaTemporalRepository) {
    
    this.historiaRepository = historiaRepository;
    this.linhaTemporalRepository = linhaTemporalRepository;
  }

  @Transactional
  public HistoriaResponseDto criar(HistoriaRequestDto dto) {
    var linhaTemporal = linhaTemporalRepository.findById(dto.linhaTemporalId())
        .orElseThrow(() -> new IllegalArgumentException("Linha temporal não encontrada com ID: " + dto.linhaTemporalId()));

    var historia = new Historia();
    
    historia.setLinhaTemporal(linhaTemporal);
    historia.setNome(dto.nome());
    historia.setDescricao(dto.descricao());
    historia.setDataHistoria(dto.dataHistoria());
    historia.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    var salva = historiaRepository.save(historia);
    
    return fromEntity(salva);
  }

  @Transactional(readOnly = true)
  public HistoriaResponseDto buscarPorId(UUID id) {
    var historia = historiaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
        .orElseThrow(() -> new IllegalArgumentException("História não encontrada com ID: " + id));
    return fromEntity(historia);
  }

  @Transactional(readOnly = true)
  public List<HistoriaResponseDto> listarAtivasPorColetivo(UUID coletivoId) {
    return historiaRepository
      .findByLinhaTemporalColetivoIdAndStatusAtivoInativoOrderByDataHistoriaDesc(coletivoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(historia -> fromEntity(historia))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<HistoriaResponseDto> listarAtivasPorLinhaTemporal(UUID linhaTemporalId) {
    return historiaRepository
      .findByLinhaTemporalIdAndStatusAtivoInativoOrderByDataHistoriaDesc(linhaTemporalId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(historia -> fromEntity(historia))
      .toList();
  }

  @Transactional
  public void desativar(UUID id) {
    var historia = historiaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
        .orElseThrow(() -> new IllegalArgumentException("História não encontrada com ID: " + id));

    historia.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    historiaRepository.save(historia);
  }

  public static HistoriaResponseDto fromEntity(Historia historia) {
    return new HistoriaResponseDto(
      historia.getId(),
      historia.getLinhaTemporal().getId(),
      historia.getLinhaTemporal().getColetivo().getId(),
      historia.getNome(),
      historia.getDescricao(),
      historia.getDataHistoria(),
      historia.getStatusAtivoInativo()
    );
  }
}