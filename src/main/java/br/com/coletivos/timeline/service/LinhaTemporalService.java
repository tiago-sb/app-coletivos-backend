package br.com.coletivos.timeline.service;

import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.timeline.dto.LinhaTemporalRequestDto;
import br.com.coletivos.timeline.dto.LinhaTemporalResponseDto;
import br.com.coletivos.timeline.model.LinhaTemporal;
import br.com.coletivos.timeline.repository.LinhaTemporalRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class LinhaTemporalService {

  private final LinhaTemporalRepository linhaTemporalRepository;
  private final ColetivoRepository coletivoRepository;

  public LinhaTemporalService(
      LinhaTemporalRepository linhaTemporalRepository,
      ColetivoRepository coletivoRepository) {

    this.linhaTemporalRepository = linhaTemporalRepository;
    this.coletivoRepository = coletivoRepository;
  }

  @Transactional
  public LinhaTemporalResponseDto criar(LinhaTemporalRequestDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
        .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    if (linhaTemporalRepository.existsByColetivoId(dto.coletivoId())) {
      throw new IllegalArgumentException("Já existe uma linha temporal cadastrada para este coletivo.");
    }

    var linhaTemporal = new LinhaTemporal();
    linhaTemporal.setColetivo(coletivo);

    var salva = linhaTemporalRepository.save(linhaTemporal);
    
    return fromEntity(salva);
  }

  @Transactional(readOnly = true)
  public LinhaTemporalResponseDto buscarPorId(UUID id) {
    var linhaTemporal = linhaTemporalRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Linha temporal não encontrada com ID: " + id));
    
    return fromEntity(linhaTemporal);
  }

  @Transactional(readOnly = true)
  public LinhaTemporalResponseDto buscarPorColetivoId(UUID coletivoId) {
    var linhaTemporal = linhaTemporalRepository.findByColetivoId(coletivoId)
        .orElseThrow(
            () -> new IllegalArgumentException("Linha temporal não encontrada para o coletivo com ID: " + coletivoId));
    
    return fromEntity(linhaTemporal);
  }

  @Transactional(readOnly = true)
  public List<LinhaTemporalResponseDto> listarTodas() {
    return linhaTemporalRepository.findAll().stream()
      .map(linhaTemporal -> fromEntity(linhaTemporal))
      .toList();
  }

  public static LinhaTemporalResponseDto fromEntity(LinhaTemporal linhaTemporal) {
    return new LinhaTemporalResponseDto(
      linhaTemporal.getId(),
      linhaTemporal.getColetivo().getId(),
      linhaTemporal.getColetivo().getNome()
    );
  }
}