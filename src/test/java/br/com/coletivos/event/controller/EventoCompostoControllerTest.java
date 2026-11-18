package br.com.coletivos.event.controller;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.event.dto.EventoCompostoResponseDTO;
import br.com.coletivos.event.dto.SubeventoResponseDTO;
import br.com.coletivos.event.model.Debate;
import br.com.coletivos.event.service.EventoCompostoService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EventoCompostoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class EventoCompostoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private EventoCompostoService eventoCompostoService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI11 - Consulta de subeventos que compõem um evento composto")
  void deveRetornarSubeventosVinculadosAoBuscarEventoCompostoPorId() throws Exception {
    // valores mockados de forma aleatória
    UUID eventoCompostoId = UUID.randomUUID();
    UUID debate01Id = UUID.randomUUID();
    UUID debate02Id = UUID.randomUUID();
    LocalDate dataInicio = LocalDate.of(2026, 12, 10);
    LocalDate dataFim = LocalDate.of(2026, 12, 12);

    Debate debate1 = Debate.builder()
      .id(debate01Id)
      .nome("Debate: Ética na Computação")
      .descricao("Mesa redonda com docentes")
      .dataInicio(dataInicio)
      .dataFim(dataInicio)
      .horaInicio(LocalTime.of(9, 0))
      .horaFim(LocalTime.of(11, 0))
      .quantidadeInscricoes(80)
      .build();

    Debate debate2 = Debate.builder()
      .id(debate02Id)
      .nome("Debate: Software Livre")
      .descricao("Painel com estudantes")
      .dataInicio(dataFim)
      .dataFim(dataFim)
      .horaInicio(LocalTime.of(14, 0))
      .horaFim(LocalTime.of(16, 0))
      .quantidadeInscricoes(80)
      .build();

    SubeventoResponseDTO sub1 = new SubeventoResponseDTO(
      debate1.getId(), 
      debate1.getNome(), 
      debate1.getDescricao(),
      debate1.getDataInicio(), 
      debate1.getDataFim(),
      debate1.getHoraInicio(), 
      debate1.getHoraFim(),
      debate1.getQuantidadeInscricoes(), 
      1
    );

    SubeventoResponseDTO sub2 = new SubeventoResponseDTO(
      debate2.getId(), 
      debate2.getNome(), 
      debate2.getDescricao(),
      debate2.getDataInicio(), 
      debate2.getDataFim(),
      debate2.getHoraInicio(), 
      debate2.getHoraFim(),
      debate2.getQuantidadeInscricoes(), 
      2
    );

    EventoCompostoResponseDTO responseDto = new EventoCompostoResponseDTO(
      eventoCompostoId,
      "Simpósio de Ciência da Computação UESB",
      "Evento com debates",
      "Módulo do Luisão - Auditório 01",
      dataInicio,
      dataFim,
      LocalTime.of(9, 0),
      LocalTime.of(16, 0),
      "coletivos.uesb.br/simposio",
      200,
      45L,
      VisibilidadePublico.AMBOS,
      StatusExecucao.AGENDADO,
      true,
      List.of(sub1, sub2)
    );

    when(eventoCompostoService.buscarPorId(eventoCompostoId)).thenReturn(responseDto);

    mockMvc.perform(get("/api/eventos/compostos/{id}", eventoCompostoId)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(eventoCompostoId.toString()))
      .andExpect(jsonPath("$.nome").value("Simpósio de Ciência da Computação UESB"))
      .andExpect(jsonPath("$.subeventos.length()").value(2))
      .andExpect(jsonPath("$.subeventos[0].id").value(debate1.getId().toString()))
      .andExpect(jsonPath("$.subeventos[0].nome").value("Debate: Ética na Computação"))
      .andExpect(jsonPath("$.subeventos[0].ordem").value(1))
      .andExpect(jsonPath("$.subeventos[1].id").value(debate2.getId().toString()))
      .andExpect(jsonPath("$.subeventos[1].nome").value("Debate: Software Livre"))
      .andExpect(jsonPath("$.subeventos[1].ordem").value(2));

    verify(eventoCompostoService, times(1)).buscarPorId(eventoCompostoId);
  }
}