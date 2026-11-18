package br.com.coletivos.agenda.service;

import br.com.coletivos.agenda.dto.AgendaRequestDto;
import br.com.coletivos.agenda.dto.AgendaResponseDto;
import br.com.coletivos.agenda.model.Agenda;
import br.com.coletivos.agenda.repository.AgendaRepository;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgendaServiceTest {

  @Mock
  private AgendaRepository agendaRepository;

  @Mock
  private ColetivoRepository coletivoRepository;

  @InjectMocks
  private AgendaService agendaService;

  @Test
  @DisplayName("TU13 - Criação de agenda com sucesso")
  void deveCriarAgendaEAssociarAColetivoExistenteComSucesso() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID agendaGeradaId = UUID.randomUUID();

    AgendaRequestDto dto = new AgendaRequestDto(coletivoId);

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("AdaLovelace");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(agendaRepository.findByColetivoId(coletivoId)).thenReturn(Optional.empty());
    when(agendaRepository.save(any(Agenda.class))).thenAnswer(invocation -> {
      Agenda agenda = invocation.getArgument(0);
      agenda.setId(agendaGeradaId);
      return agenda;
    });

    AgendaResponseDto response = agendaService.criar(dto);

    assertNotNull(response);
    assertEquals(agendaGeradaId, response.id());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals("AdaLovelace", response.nomeColetivo());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(agendaRepository, times(1)).findByColetivoId(coletivoId);
    verify(agendaRepository, times(1)).save(any(Agenda.class));
  }

  @Test
  @DisplayName("TU14 - Busca de agenda por ID inexistente")
  void deveLancarExcecaoAoBuscarAgendaPorIdInexistente() {
    // valores mockados de forma aleatória  
    UUID idInexistente = UUID.randomUUID();
    when(agendaRepository.findById(idInexistente)).thenReturn(Optional.empty());

    IllegalArgumentException exception = assertThrows(
      IllegalArgumentException.class,
      () -> agendaService.buscarPorId(idInexistente)
    );

    assertEquals("Agenda não encontrada com ID: " + idInexistente, exception.getMessage());
    verify(agendaRepository, times(1)).findById(idInexistente);
  }
}