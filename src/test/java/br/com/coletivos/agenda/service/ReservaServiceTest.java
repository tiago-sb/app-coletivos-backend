package br.com.coletivos.agenda.service;

import br.com.coletivos.agenda.dto.ReservaRequestDTO;
import br.com.coletivos.agenda.repository.AgendaRepository;
import br.com.coletivos.agenda.repository.ReservaRepository;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTest {

  @Mock
  private ReservaRepository reservaRepository;

  @Mock
  private AgendaRepository agendaRepository;

  @Mock
  private EventRepository eventRepository;

  @Mock
  private MembroRepository membroRepository;

  @InjectMocks
  private ReservaService reservaService;

  @Test
  @DisplayName("TU15 - Impedir criação de reserva com agenda inexistente")
  void deveImpedirCriacaoDeReservaQuandoAgendaNaoExiste() {
    // valores mockados de forma aleatória
    UUID agendaInexistenteId = UUID.randomUUID();
    UUID membroId = UUID.randomUUID();

    ReservaRequestDTO dto = new ReservaRequestDTO(
      agendaInexistenteId,
      membroId,
      null,
      "Reunião Geral",
      "Alinhamento semestral",
      LocalDate.of(2026, 11, 20),
      LocalDate.of(2026, 11, 20),
      LocalTime.of(14, 0),
      LocalTime.of(16, 0),
      null
    );

    when(agendaRepository.findById(agendaInexistenteId)).thenReturn(Optional.empty());

    IllegalArgumentException exception = assertThrows(
      IllegalArgumentException.class,
      () -> reservaService.criar(dto)
    );

    assertEquals("Agenda não encontrada com ID: " + agendaInexistenteId, exception.getMessage());

    verify(agendaRepository, times(1)).findById(agendaInexistenteId);
    verify(membroRepository, never()).findById(any());
    verify(reservaRepository, never()).save(any());
  }
}