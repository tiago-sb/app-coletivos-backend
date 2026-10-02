package br.com.coletivos.publication.service;

import br.com.coletivos.collective.repository.ColetivoRepository;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.common.model.PrioridadeAviso;

import br.com.coletivos.event.repository.EventRepository;

import br.com.coletivos.publication.dto.AvisoRequestDTO;
import br.com.coletivos.publication.dto.AvisoResponseDTO;
import br.com.coletivos.publication.model.Aviso;
import br.com.coletivos.publication.repository.AvisoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AvisoService {

  private final AvisoRepository avisoRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;

  public AvisoService(
      AvisoRepository avisoRepository,
      ColetivoRepository coletivoRepository,
      EventRepository eventRepository) {
    
    this.avisoRepository = avisoRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
  }

  @Transactional
  public AvisoResponseDTO criar(AvisoRequestDTO dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
        .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    var aviso = Aviso.builder()
        .id(UUID.randomUUID())
        .titulo(dto.titulo())
        .conteudo(dto.conteudo())
        .coletivo(coletivo)
        .statusPublicacao(dto.statusPublicacao() != null ? dto.statusPublicacao() : StatusPublicacao.NEGADA)
        .visibilidadePublico(dto.visibilidadePublico() != null ? dto.visibilidadePublico() : VisibilidadePublico.INTERNO)
        .dataExpiracao(dto.dataExpiracao())
        .prioridade(dto.prioridade() != null ? dto.prioridade() : PrioridadeAviso.NORMAL)
        .fixado(dto.fixado() != null ? dto.fixado() : false)
        .build();

    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId())
          .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + dto.eventoId()));
      aviso.setEvento(evento);
    }

    var salvo = avisoRepository.save(aviso);
    
    return fromEntity(salvo);
  }

  @Transactional
  public AvisoResponseDTO alterar(UUID id, AvisoRequestDTO dto) {
    var aviso = buscarAvisoOuLancarExcecao(id);

    aviso.setTitulo(dto.titulo());
    aviso.setConteudo(dto.conteudo());
    aviso.setDataExpiracao(dto.dataExpiracao());

    if (dto.prioridade() != null) aviso.setPrioridade(dto.prioridade());
    if (dto.fixado() != null) aviso.setFixado(dto.fixado());
    if (dto.statusPublicacao() != null) aviso.setStatusPublicacao(dto.statusPublicacao());
    if (dto.visibilidadePublico() != null) aviso.setVisibilidadePublico(dto.visibilidadePublico());

    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId())
          .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + dto.eventoId()));
      aviso.setEvento(evento);
    } else {
      aviso.setEvento(null);
    }

    var salvo = avisoRepository.save(aviso);
    
    return fromEntity(salvo);
  }

  @Transactional
  public AvisoResponseDTO alternarFixado(UUID id) {
    var aviso = buscarAvisoOuLancarExcecao(id);
    aviso.setFixado(!aviso.getFixado());
    var salvo = avisoRepository.save(aviso);
    
    return fromEntity(salvo);
  }

  @Transactional(readOnly = true)
  public AvisoResponseDTO buscarPorId(UUID id) {
    var aviso = buscarAvisoOuLancarExcecao(id);
    
    return fromEntity(aviso);
  }

  @Transactional(readOnly = true)
  public List<AvisoResponseDTO> listarAtivosPorColetivo(UUID coletivoId) {
    return avisoRepository.findAtivosPorColetivo(coletivoId, LocalDateTime.now()).stream()
      .map(aviso -> fromEntity(aviso))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<AvisoResponseDTO> listarFixadosPorColetivo(UUID coletivoId) {
    return avisoRepository.findFixadosPorColetivo(coletivoId, LocalDateTime.now()).stream()
      .map(aviso -> fromEntity(aviso))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<AvisoResponseDTO> listarAtivosPorEvento(UUID eventoId) {
    return avisoRepository.findAtivosPorEvento(eventoId, LocalDateTime.now()).stream()
      .map(aviso -> fromEntity(aviso))
      .toList();
  }

  private Aviso buscarAvisoOuLancarExcecao(UUID id) {
    return avisoRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Aviso não encontrado com ID: " + id));
  }

  public static AvisoResponseDTO fromEntity(Aviso aviso) {
    boolean estaExpirado = aviso.getDataExpiracao() != null 
        && aviso.getDataExpiracao().isBefore(LocalDateTime.now());

    return new AvisoResponseDTO(
      aviso.getId(),
      aviso.getTitulo(),
      aviso.getConteudo(),
      aviso.getColetivo() != null ? aviso.getColetivo().getId() : null,
      aviso.getColetivo() != null ? aviso.getColetivo().getNome() : null,
      aviso.getEvento() != null ? aviso.getEvento().getId() : null,
      aviso.getEvento() != null ? aviso.getEvento().getNome() : null,
      aviso.getStatusPublicacao(),
      aviso.getVisibilidadePublico(),
      aviso.getDataExpiracao(),
      aviso.getPrioridade(),
      aviso.getFixado(),
      estaExpirado
    );
  }
}