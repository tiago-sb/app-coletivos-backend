package br.com.coletivos.agenda.service;

import br.com.coletivos.agenda.dto.AgendaRequestDto;
import br.com.coletivos.agenda.dto.AgendaResponseDto;

import br.com.coletivos.agenda.model.Agenda;

import br.com.coletivos.agenda.repository.AgendaRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AgendaService {
  private final AgendaRepository agendaRepository;
  private final ColetivoRepository coletivoRepository;

  public AgendaService(AgendaRepository agendaRepository, ColetivoRepository coletivoRepository) {
    this.agendaRepository = agendaRepository;
    this.coletivoRepository = coletivoRepository;
  }

  @Transactional
  public AgendaResponseDto criar(AgendaRequestDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    agendaRepository.findByColetivoId(dto.coletivoId()).ifPresent(a -> {
      throw new IllegalArgumentException("Já existe uma agenda cadastrada para este coletivo.");
    });

    var agenda = new Agenda();
    agenda.setColetivo(coletivo);

    var salva = agendaRepository.save(agenda);
    
    return fromEntity(salva);
  }

  @Transactional(readOnly = true)
  public AgendaResponseDto buscarPorId(UUID id) {
    var agenda = agendaRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada com ID: " + id));
    
    return fromEntity(agenda);
  }

  @Transactional(readOnly = true)
  public AgendaResponseDto buscarPorColetivoId(UUID coletivoId) {
    var agenda = agendaRepository.findByColetivoId(coletivoId)
      .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada para o coletivo com ID: " + coletivoId));
  
    return fromEntity(agenda);
  }

  @Transactional(readOnly = true)
  public List<AgendaResponseDto> listarTodas() {
    return agendaRepository.findAll().stream()
      .map(agenda -> fromEntity(agenda))
      .toList();
  }

  public static AgendaResponseDto fromEntity(Agenda agenda) {
    return new AgendaResponseDto(
      agenda.getId(),
      agenda.getColetivo().getId(),
      agenda.getColetivo().getNome()
    );
  }
}