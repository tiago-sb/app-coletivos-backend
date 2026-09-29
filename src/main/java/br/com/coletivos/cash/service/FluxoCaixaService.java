package br.com.coletivos.cash.service;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteResponseDto;
import br.com.coletivos.cash.dto.FluxoCaixaRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaResponseDto;
import br.com.coletivos.cash.dto.ResumoFinanceiroDto;

import br.com.coletivos.cash.model.FluxoCaixa;
import br.com.coletivos.cash.model.FluxoCaixaComprovante;
import br.com.coletivos.common.model.TipoMovimentacao;

import br.com.coletivos.cash.repository.FluxoCaixaComprovanteRepository;
import br.com.coletivos.cash.repository.FluxoCaixaRepository;

import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.repository.MembroRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FluxoCaixaService {
  private final FluxoCaixaRepository fluxoCaixaRepository;
  private final FluxoCaixaComprovanteRepository comprovanteRepository;
  private final ColetivoRepository coletivoRepository;
  private final MembroRepository membroRepository;

  public FluxoCaixaService(
      FluxoCaixaRepository fluxoCaixaRepository,
      FluxoCaixaComprovanteRepository comprovanteRepository,
      ColetivoRepository coletivoRepository,
      MembroRepository membroRepository) {
    
    this.fluxoCaixaRepository = fluxoCaixaRepository;
    this.comprovanteRepository = comprovanteRepository;
    this.coletivoRepository = coletivoRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public FluxoCaixaResponseDto criar(FluxoCaixaRequestDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
        .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    var membro = membroRepository.findById(dto.membroResponsavelId())
        .orElseThrow(() -> new IllegalArgumentException("Membro não encontrado com ID: " + dto.membroResponsavelId()));

    var fluxo = new FluxoCaixa();
    fluxo.setColetivo(coletivo);
    fluxo.setMembroResponsavel(membro);
    fluxo.setTipo(dto.tipo());
    fluxo.setCategoria(dto.categoria());
    fluxo.setDescricao(dto.descricao());
    fluxo.setValor(dto.valor());
    fluxo.setDataMovimentacao(dto.dataMovimentacao());
    fluxo.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    var fluxoSalvo = fluxoCaixaRepository.save(fluxo);

    List<FluxoCaixaComprovanteResponseDto> comprovantesResponse = new ArrayList<>();

    if (dto.urlComprovantes() != null && !dto.urlComprovantes().isEmpty()) {
      var comprovantes = dto.urlComprovantes().stream().map(url -> {
        var comprovante = new FluxoCaixaComprovante();
        comprovante.setFluxoCaixa(fluxoSalvo);
        comprovante.setUrlComprovante(url);
        
        return comprovante;
      }).toList();

      var salvos = comprovanteRepository.saveAll(comprovantes);
      comprovantesResponse = salvos.stream()
        .map(comprovante -> FluxoCaixaComprovanteService.fromEntity(comprovante))
        .toList();
    }

    return fromEntity(fluxoSalvo, comprovantesResponse);
  }

  @Transactional(readOnly = true)
  public FluxoCaixaResponseDto buscarPorId(UUID id) {
    var fluxo = fluxoCaixaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
        .orElseThrow(() -> new IllegalArgumentException("Movimentação não encontrada com ID: " + id));

    var comprovantes = comprovanteRepository.findByFluxoCaixaId(id).stream()
      .map(comprovante -> FluxoCaixaComprovanteService.fromEntity(comprovante))
      .toList();

    return fromEntity(fluxo, comprovantes);
  }

  @Transactional(readOnly = true)
  public List<FluxoCaixaResponseDto> listarPorColetivo(UUID coletivoId) {
    return fluxoCaixaRepository.findByColetivoIdAndStatusAtivoInativoOrderByDataMovimentacaoDesc(coletivoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(fluxo -> {
        var comprovantes = comprovanteRepository.findByFluxoCaixaId(fluxo.getId()).stream()
            .map(comprovante -> FluxoCaixaComprovanteService.fromEntity(comprovante))
            .toList();

        return fromEntity(fluxo, comprovantes);
      })
      .toList();
  }

  @Transactional(readOnly = true)
  public List<FluxoCaixaResponseDto> listarPorColetivoETipo(UUID coletivoId, TipoMovimentacao tipo) {
    return fluxoCaixaRepository.findByColetivoIdAndTipoAndStatusAtivoInativoOrderByDataMovimentacaoDesc(coletivoId, tipo, StatusAtivoInativo.ATIVO)
      .stream()
      .map(fluxo -> {
        var comprovantes = comprovanteRepository.findByFluxoCaixaId(fluxo.getId()).stream()
          .map(comprovante -> FluxoCaixaComprovanteService.fromEntity(comprovante))
          .toList();
        
        return fromEntity(fluxo, comprovantes);
      })
      .toList();
  }

  @Transactional(readOnly = true)
  public ResumoFinanceiroDto obterResumoFinanceiro(UUID coletivoId) {
    if (!coletivoRepository.existsById(coletivoId)) {
      throw new IllegalArgumentException("Coletivo não encontrado com ID: " + coletivoId);
    }

    // vou trabalhar aqui com entradas
    var entradas = fluxoCaixaRepository.findByColetivoIdAndTipoAndStatusAtivoInativoOrderByDataMovimentacaoDesc(coletivoId, TipoMovimentacao.ENTRADA, StatusAtivoInativo.ATIVO)
      .stream()
      .map(FluxoCaixa::getValor) // seleciono os valores da entidade
      .reduce(BigDecimal.ZERO, BigDecimal::add); // começando com 0 eu vou somando as entradas

    // vou trabalhar aqui com entradas
    var saidas = fluxoCaixaRepository.findByColetivoIdAndTipoAndStatusAtivoInativoOrderByDataMovimentacaoDesc(coletivoId, TipoMovimentacao.SAIDA, StatusAtivoInativo.ATIVO)
        .stream()
        .map(FluxoCaixa::getValor) // seleciono os valores da entidade
        .reduce(BigDecimal.ZERO, BigDecimal::add); // começando com 0 eu vou somando as entradas

    // saldo = Sum(entradas) - Sum(saidas)
    var saldo = entradas.subtract(saidas);

    return new ResumoFinanceiroDto(coletivoId, entradas, saidas, saldo);
  }

  @Transactional
  public void desativar(UUID id) {
    var fluxo = fluxoCaixaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
        .orElseThrow(() -> new IllegalArgumentException("Movimentação não encontrada com ID: " + id));

    fluxo.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    fluxoCaixaRepository.save(fluxo);
  }
  
  @Transactional
  public void ativar(UUID id) {
    var fluxo = fluxoCaixaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.INATIVO)
        .orElseThrow(() -> new IllegalArgumentException("Movimentação não encontrada com ID: " + id));

    fluxo.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);
    
    fluxoCaixaRepository.save(fluxo);
  }

  public static FluxoCaixaResponseDto fromEntity(
        FluxoCaixa fluxo, 
        List<FluxoCaixaComprovanteResponseDto> comprovantes) {
    return new FluxoCaixaResponseDto(
        fluxo.getId(),
        fluxo.getColetivo().getId(),
        fluxo.getMembroResponsavel().getMembroId(),
        fluxo.getMembroResponsavel().getNome(),
        fluxo.getTipo(),
        fluxo.getCategoria(),
        fluxo.getDescricao(),
        fluxo.getValor(),
        fluxo.getDataMovimentacao(),
        fluxo.getStatusAtivoInativo(),
        comprovantes
    );
  }
}
