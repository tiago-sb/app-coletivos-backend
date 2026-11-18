package br.com.coletivos.event.service;

import br.com.coletivos.event.dto.EventoCompostoRequestDTO;
import br.com.coletivos.event.dto.EventoCompostoResponseDTO;
import br.com.coletivos.event.dto.SubeventoResponseDTO;

import br.com.coletivos.event.model.EventoComposto;
import br.com.coletivos.event.model.EventoSubevento;
import br.com.coletivos.event.model.EventoSubeventoId;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.event.repository.EventoCompostoRepository;

import br.com.coletivos.enrollment.repository.InscricaoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class EventoCompostoService {
  private final EventoCompostoRepository eventoCompostoRepository;
  private final EventRepository eventRepository;
  private final InscricaoRepository inscricaoRepository;

  public EventoCompostoService(
      EventoCompostoRepository eventoCompostoRepository,
      EventRepository eventRepository,
      InscricaoRepository inscricaoRepository) {
    
    this.eventoCompostoRepository = eventoCompostoRepository;
    this.eventRepository = eventRepository;
    this.inscricaoRepository = inscricaoRepository;
  }

  @Transactional
  public EventoCompostoResponseDTO criar(EventoCompostoRequestDTO dto) {
    if (dto.dataFim().isBefore(dto.dataInicio())) {
      throw new IllegalArgumentException("A data final do evento composto não pode ser anterior à data inicial.");
    }

    var composto = EventoComposto.builder()
        .nome(dto.nome())
        .descricao(dto.descricao())
        .localizacao(dto.localizacao())
        .dataInicio(dto.dataInicio())
        .dataFim(dto.dataFim())
        .horaInicio(dto.horaInicio())
        .horaFim(dto.horaFim())
        .linkExterno(dto.linkExterno())
        .quantidadeInscricoes(dto.quantidadeInscricoes())
        .visibilidadePublico(dto.visibilidadePublico())
        .statusExecucao(dto.statusExecucao())
        .permiteInscricaoAvulsa(dto.permiteInscricaoAvulsa() != null ? dto.permiteInscricaoAvulsa() : true)
        .subeventos(new ArrayList<>())
        .build();

    var salvo = eventoCompostoRepository.save(composto);
    vincularSubeventos(salvo, dto);
    salvo = eventoCompostoRepository.save(salvo);

    return fromEntity(salvo, 0);
  }

  @Transactional
  public EventoCompostoResponseDTO alterar(UUID id, EventoCompostoRequestDTO dto) {
    if (dto.dataFim().isBefore(dto.dataInicio())) {
      throw new IllegalArgumentException("A data final do evento composto não pode ser anterior à data inicial.");
    }

    var composto = eventoCompostoRepository.findByIdWithSubeventos(id)
      .orElseThrow(() -> new IllegalArgumentException("Evento composto não encontrado com ID: " + id));

    composto.setNome(dto.nome());
    composto.setDescricao(dto.descricao());
    composto.setLocalizacao(dto.localizacao());
    composto.setDataInicio(dto.dataInicio());
    composto.setDataFim(dto.dataFim());
    composto.setHoraInicio(dto.horaInicio());
    composto.setHoraFim(dto.horaFim());
    composto.setLinkExterno(dto.linkExterno());
    composto.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    composto.setVisibilidadePublico(dto.visibilidadePublico());
    composto.setStatusExecucao(dto.statusExecucao());

    if (dto.permiteInscricaoAvulsa() != null) {
      composto.setPermiteInscricaoAvulsa(dto.permiteInscricaoAvulsa());
    }

    // Limpa os vínculos antigos e reatribui a nova lista de subeventos
    composto.getSubeventos().clear();
    vincularSubeventos(composto, dto);

    var salvo = eventoCompostoRepository.save(composto);
    long totalInscritos = inscricaoRepository.countByEventoId(id);

    return fromEntity(salvo, totalInscritos);
  }

  @Transactional(readOnly = true)
  public EventoCompostoResponseDTO buscarPorId(UUID id) {
    var composto = eventoCompostoRepository.findByIdWithSubeventos(id)
        .orElseThrow(() -> new IllegalArgumentException("Evento composto não encontrado com ID: " + id));

    long totalInscritos = inscricaoRepository.countByEventoId(id);
    return fromEntity(composto, totalInscritos);
  }

  private void vincularSubeventos(EventoComposto composto, EventoCompostoRequestDTO dto) {
    if (dto.subeventos() != null && !dto.subeventos().isEmpty()) {
      for (var subItem : dto.subeventos()) {
        if (subItem.subeventoId().equals(composto.getId())) {
          throw new IllegalArgumentException("Um evento composto não pode conter a si mesmo como subevento.");
        }

        var subevento = eventRepository.findById(subItem.subeventoId())
            .orElseThrow(() -> new IllegalArgumentException("Subevento não encontrado com ID: " + subItem.subeventoId()));

        var associacao = EventoSubevento.builder()
            .id(new EventoSubeventoId(composto.getId(), subevento.getId()))
            .eventoComposto(composto)
            .subevento(subevento)
            .ordem(subItem.ordem())
            .build();

        composto.getSubeventos().add(associacao);
      }
    }
  }

  public static EventoCompostoResponseDTO fromEntity(EventoComposto composto, long totalInscritos) {
    var subeventosList = composto.getSubeventos() != null ? composto.getSubeventos().stream()
      .map(es -> new SubeventoResponseDTO(
        es.getSubevento().getId(),
        es.getSubevento().getNome(),
        es.getSubevento().getDescricao(),
        es.getSubevento().getDataInicio(),
        es.getSubevento().getDataFim(),
        es.getSubevento().getHoraInicio(),
        es.getSubevento().getHoraFim(),
        es.getSubevento().getQuantidadeInscricoes(),
        es.getOrdem()))
      .toList() : List.<SubeventoResponseDTO>of();

    return new EventoCompostoResponseDTO(
      composto.getId(),
      composto.getNome(),
      composto.getDescricao(),
      composto.getLocalizacao(),
      composto.getDataInicio(),
      composto.getDataFim(),
      composto.getHoraInicio(),
      composto.getHoraFim(),
      composto.getLinkExterno(),
      composto.getQuantidadeInscricoes(),
      totalInscritos,
      composto.getVisibilidadePublico(),
      composto.getStatusExecucao(),
      composto.getPermiteInscricaoAvulsa(),
      subeventosList
    );
  }
}
