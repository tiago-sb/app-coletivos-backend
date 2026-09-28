package br.com.coletivos.agenda.service;

import br.com.coletivos.agenda.repository.AgendaRepository;

import br.com.coletivos.agenda.dto.ReservaRequestDTO;
import br.com.coletivos.agenda.dto.ReservaResponseDTO;
import br.com.coletivos.agenda.model.Reserva;

import br.com.coletivos.agenda.repository.ReservaRepository;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ReservaService {
  private final ReservaRepository reservaRepository;
  private final AgendaRepository agendaRepository;
  private final EventRepository eventRepository;
  private final MembroRepository membroRepository;

  public ReservaService(
          ReservaRepository reservaRepository,
          AgendaRepository agendaRepository,
          EventRepository eventRepository,
          MembroRepository membroRepository) {
    this.reservaRepository = reservaRepository;
    this.agendaRepository = agendaRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public ReservaResponseDTO criar(ReservaRequestDTO dto) {
    var agenda = agendaRepository.findById(dto.agendaId())
      .orElseThrow(() -> new IllegalArgumentException("Agenda não encontrada com ID: " + dto.agendaId()));

    var membro = membroRepository.findById(dto.membroId())
      .orElseThrow(() -> new IllegalArgumentException("Membro não encontrado com ID: " + dto.membroId()));

    var reserva = new Reserva();
    reserva.setAgenda(agenda);
    reserva.setMembro(membro);
    reserva.setNome(dto.nome());
    reserva.setDescricao(dto.descricao());
    reserva.setDataInicio(dto.dataInicio());
    reserva.setDataFim(dto.dataFim());
    reserva.setHoraInicio(dto.horaInicio());
    reserva.setHoraFim(dto.horaFim());
    reserva.setStatusExecucao(dto.statusExecucao());

    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId())
              .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + dto.eventoId()));
      
      reserva.setEvento(evento);
    }

    var salva = reservaRepository.save(reserva);
    
    return fromEntity(salva);
  }

  @Transactional(readOnly = true)
  public List<ReservaResponseDTO> listarPorAgenda(UUID agendaId) {
    return reservaRepository.findByAgendaId(agendaId).stream()
      .map(reserva -> fromEntity(reserva))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<ReservaResponseDTO> listarPorColetivo(UUID coletivoId) {
    return reservaRepository.findByAgendaColetivoId(coletivoId).stream()
      .map(reserva -> fromEntity(reserva))
      .toList();
  }

  @Transactional
  public void deletar(UUID id) {
    if (!reservaRepository.existsById(id)) {
      throw new IllegalArgumentException("Reserva não encontrada com ID: " + id);
    }
    
    reservaRepository.deleteById(id);
  }

  public static ReservaResponseDTO fromEntity(Reserva reserva) {
    return new ReservaResponseDTO(
      reserva.getId(),
      reserva.getAgenda().getId(),
      reserva.getAgenda().getColetivo().getId(),
      reserva.getEvento() != null ? reserva.getEvento().getId() : null,
      reserva.getEvento() != null ? reserva.getEvento().getNome() : null,
      reserva.getMembro().getMembroId(),
      reserva.getMembro().getNome(),
      reserva.getNome(),
      reserva.getDescricao(),
      reserva.getDataInicio(),
      reserva.getDataFim(),
      reserva.getHoraInicio(),
      reserva.getHoraFim(),
      reserva.getStatusExecucao()
    );
  }
}