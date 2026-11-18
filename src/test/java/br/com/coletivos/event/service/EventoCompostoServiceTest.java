package br.com.coletivos.event.service;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.enrollment.repository.InscricaoRepository;
import br.com.coletivos.event.dto.EventoCompostoRequestDTO;
import br.com.coletivos.event.dto.EventoCompostoResponseDTO;
import br.com.coletivos.event.dto.SubeventoItemDTO;
import br.com.coletivos.event.model.Artistico;
import br.com.coletivos.event.model.EventoComposto;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.event.repository.EventoCompostoRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EventoCompostoServiceTest {

  @Mock
  private EventoCompostoRepository eventoCompostoRepository;

  @Mock
  private EventRepository eventRepository;

  @Mock
  private InscricaoRepository inscricaoRepository;

  @InjectMocks
  private EventoCompostoService eventoCompostoService;

  @Test
  @DisplayName("TU20 - Criar evento composto com sucesso")
  void deveCriarEventoCompostoComSucessoQuandoDadosForemValidos() {
    // valores mockados de forma aleatória
    LocalDate inicio = LocalDate.of(2026, 9, 15);
    LocalDate fim = LocalDate.of(2026, 9, 17);
    UUID grupoOrigemId = UUID.randomUUID(), grupoAlvoId = grupoOrigemId;
    UUID papelOrigemId = UUID.randomUUID(), papelAlvoId = papelOrigemId;

    EventoCompostoRequestDTO dto = new EventoCompostoRequestDTO(
      "Lovelace Week",
      "Evento de extensão da UESB organizado pelo coletivo Lovelace",
      "Campus Vitória da Conquista, Bahia",
      inicio,
      fim,
      LocalTime.of(8, 0),
      LocalTime.of(22, 0),
      "coletivos.uesb.br/semana",
      300,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      grupoOrigemId,
      papelOrigemId,
      grupoAlvoId,
      papelAlvoId,
      true,
      List.of()
    );

    when(eventoCompostoRepository.save(any(EventoComposto.class)))
      .thenAnswer(invocation -> invocation.getArgument(0));

    EventoCompostoResponseDTO response = eventoCompostoService.criar(dto);

    assertNotNull(response);
    assertNotNull(response.id());
    assertEquals("Lovelace Week", response.nome());
    assertTrue(response.permiteInscricaoAvulsa());
    assertTrue(response.subeventos().isEmpty());

    verify(eventoCompostoRepository, times(1)).save(any(EventoComposto.class));
    verify(eventRepository, never()).findById(any());
  }

  @Test
  @DisplayName("TU21 - Adicionar subevento (artístico) a evento composto")
  void deveAssociarSubeventoArtisticoAEventoCompostoComSucesso() {
    // valores mockados de forma aleatória
    UUID subeventoArtisticoId = UUID.randomUUID();
    LocalDate inicioEvento = LocalDate.of(2026, 9, 15);
    LocalDate fimEvento = LocalDate.of(2026, 9, 17);
    UUID grupoOrigemId = UUID.randomUUID(), grupoAlvoId = grupoOrigemId;
    UUID papelOrigemId = UUID.randomUUID(), papelAlvoId = papelOrigemId;

    Artistico subeventoArtistico = Artistico.builder()
      .id(subeventoArtisticoId)
      .nome("Show de Abertura")
      .descricao("Apresentação musical")
      .dataInicio(inicioEvento)
      .dataFim(fimEvento)
      .horaInicio(LocalTime.of(19, 0))
      .horaFim(LocalTime.of(21, 0))
      .quantidadeInscricoes(100)
      .build();

    SubeventoItemDTO itemSubevento = new SubeventoItemDTO(
      subeventoArtisticoId, 
      1);

    EventoCompostoRequestDTO dto = new EventoCompostoRequestDTO(
      "Lovelace Week",
      "Evento de extensão da UESB organizado pelo coletivo Lovelace",
      "Campus Vitória da Conquista, Bahia",
      inicioEvento,
      fimEvento,
      LocalTime.of(14, 0),
      LocalTime.of(22, 0),
      null,
      500,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      grupoOrigemId,
      papelOrigemId,
      grupoAlvoId,
      papelAlvoId,
      true,
      List.of(itemSubevento)
    );

    when(eventRepository.findById(subeventoArtisticoId)).thenReturn(Optional.of(subeventoArtistico));
    when(eventoCompostoRepository.save(any(EventoComposto.class)))
      .thenAnswer(invocation -> invocation.getArgument(0));

    EventoCompostoResponseDTO response = eventoCompostoService.criar(dto);

    assertNotNull(response);
    assertEquals(1, response.subeventos().size());
    assertEquals(subeventoArtisticoId, response.subeventos().get(0).id());
    assertEquals("Show de Abertura", response.subeventos().get(0).nome());
    assertEquals(1, response.subeventos().get(0).ordem());

    verify(eventRepository, times(1)).findById(subeventoArtisticoId);
    verify(eventoCompostoRepository, times(1)).save(any(EventoComposto.class));
  }
}