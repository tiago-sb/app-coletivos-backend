package br.com.coletivos.agenda.controller;

import br.com.coletivos.agenda.dto.ReservaRequestDTO;
import br.com.coletivos.agenda.dto.ReservaResponseDTO;
import br.com.coletivos.agenda.service.ReservaService;
import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;

import com.fasterxml.jackson.databind.ObjectMapper;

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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReservaController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class ReservaControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private ReservaService reservaService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI06 - Agendamento de reserva com conflito de horário")
  void deveRetornarErroQuandoHouverConflitoDeHorarioNaReserva() throws Exception {
    // valores mockados de forma aleatória
    UUID agendaId = UUID.randomUUID();
    UUID coletivoOuEventoId = UUID.randomUUID();
    UUID membroId = UUID.randomUUID();

    ReservaRequestDTO dto = new ReservaRequestDTO(
      agendaId,
      coletivoOuEventoId,
      membroId,
      "Reunião de Planejamento do Coletivo",
      "Reunião do coletivo",
      LocalDate.of(2026, 11, 20),
      LocalDate.of(2026, 11, 20),
      LocalTime.of(14, 0),
      LocalTime.of(16, 0),
      StatusExecucao.AGENDADO
    );

    when(reservaService.criar(any(ReservaRequestDTO.class)))
        .thenThrow(new IllegalArgumentException("Já existe uma reserva agendada para este horário."));

    mockMvc.perform(post("/api/reservas")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(dto)))
      .andExpect(status().is4xxClientError());

    verify(reservaService, times(1)).criar(any(ReservaRequestDTO.class));
  }

  @Test
  @DisplayName("TI07 - Listagem de reservas por agenda do coletivo")
  void deveListarReservasPorColetivoComSucesso() throws Exception {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID agendaId = UUID.randomUUID();
    UUID reservaId = UUID.randomUUID();
    UUID membroId = UUID.randomUUID();

    ReservaResponseDTO reservaDto = new ReservaResponseDTO(
      reservaId,
      agendaId,
      coletivoId,
      null,
      null,
      membroId,
      "Usuário Teste",
      "Oficina de Git e GitHub",
      "Capacitação para novos membros",
      LocalDate.of(2026, 11, 22),
      LocalDate.of(2026, 11, 22),
      LocalTime.of(9, 0),
      LocalTime.of(12, 0),
      StatusExecucao.AGENDADO
    );

    when(reservaService.listarPorColetivo(coletivoId)).thenReturn(List.of(reservaDto));

    mockMvc.perform(get("/api/reservas/coletivo/{coletivoId}", coletivoId)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.length()").value(1))
      .andExpect(jsonPath("$[0].id").value(reservaId.toString()))
      .andExpect(jsonPath("$[0].coletivoId").value(coletivoId.toString()))
      .andExpect(jsonPath("$[0].nome").value("Oficina de Git e GitHub"));

    verify(reservaService, times(1)).listarPorColetivo(coletivoId);
  }
}