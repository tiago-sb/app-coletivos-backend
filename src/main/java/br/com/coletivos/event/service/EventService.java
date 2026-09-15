package br.com.coletivos.event.service;

import br.com.coletivos.event.repository.EventRepository;

import br.com.coletivos.event.model.Event;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class EventService {
  protected final EventRepository eventRepository; 

  public EventService(EventRepository eventoRepository) {
    this.eventRepository = eventoRepository;
  }

  @Transactional(readOnly = true)
  public List<Event> listarTodos() {
    return eventRepository.findAll();
  }

  @Transactional(readOnly = true)
  public Event buscarPorId(UUID id) {
    return eventRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Evento não encontrado com ID: " + id));
  }

  @Transactional
  public void deletar(UUID id) {
    var evento = buscarPorId(id);
    eventRepository.delete(evento);
  }
}
