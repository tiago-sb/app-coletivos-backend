package br.com.coletivos.cash.service;

import java.util.List;
import java.util.UUID;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteResponseDto;
import br.com.coletivos.cash.model.FluxoCaixaComprovante;
import br.com.coletivos.cash.repository.FluxoCaixaComprovanteRepository;
import br.com.coletivos.cash.repository.FluxoCaixaRepository;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteRequestDto;
import org.springframework.stereotype.Service;

import br.com.coletivos.common.model.StatusAtivoInativo;

import jakarta.transaction.Transactional;

@Service
public class FluxoCaixaComprovanteService {
  private final FluxoCaixaComprovanteRepository comprovanteRepository;
  private final FluxoCaixaRepository fluxoCaixaRepository;

  public FluxoCaixaComprovanteService(
      FluxoCaixaComprovanteRepository comprovanteRepository,
      FluxoCaixaRepository fluxoCaixaRepository) {
    this.comprovanteRepository = comprovanteRepository;
    this.fluxoCaixaRepository = fluxoCaixaRepository;
  }

  @Transactional 
  public FluxoCaixaComprovanteResponseDto adicionarComprovante(UUID fluxoCaixaId, FluxoCaixaComprovanteRequestDto dto) {
    var fluxo = fluxoCaixaRepository.findByIdAndStatusAtivoInativo(fluxoCaixaId, StatusAtivoInativo.ATIVO)
      .orElseThrow(() -> new IllegalArgumentException("Movimentação financeira não encontrada com ID: " + fluxoCaixaId));

    var comprovante = new FluxoCaixaComprovante();
    comprovante.setFluxoCaixa(fluxo);
    comprovante.setUrlComprovante(dto.urlComprovante());

    var salvo = comprovanteRepository.save(comprovante);
    
    return fromEntity(salvo);
  }

  @Transactional
  public List<FluxoCaixaComprovanteResponseDto> listarPorFluxoCaixa(UUID fluxoCaixaId) {
    if (!fluxoCaixaRepository.existsById(fluxoCaixaId)) {
      throw new IllegalArgumentException("Movimentação financeira não encontrada com ID: " + fluxoCaixaId);
    }

    // lista os comprovantes associados a um fluxo de caixa
    return comprovanteRepository.findByFluxoCaixaId(fluxoCaixaId).stream()
      .map(comprovante -> fromEntity(comprovante))
      .toList();
  }

  @Transactional
  public void deletarComprovante(UUID fluxoCaixaId, UUID comprovanteId) {
    var comprovante = comprovanteRepository.findByIdAndFluxoCaixaId(comprovanteId, fluxoCaixaId)
      .orElseThrow(() -> new IllegalArgumentException(
          "Comprovante não encontrado com ID: " + comprovanteId + " para a movimentação: " + fluxoCaixaId));

    comprovanteRepository.delete(comprovante);
  }
  
  public static FluxoCaixaComprovanteResponseDto fromEntity(FluxoCaixaComprovante comprovante) {
    return new FluxoCaixaComprovanteResponseDto(
      comprovante.getId(),
      comprovante.getFluxoCaixa().getId(),
      comprovante.getUrlComprovante()
    );
  }
}
