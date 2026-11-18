package br.com.coletivos.timeline.controller;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.timeline.dto.HistoriaRequestDto;
import br.com.coletivos.timeline.dto.HistoriaResponseDto;
import br.com.coletivos.timeline.service.HistoriaService;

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
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HistoriaController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class HistoriaControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private HistoriaService historiaService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI12 - Fixação de história na linha temporal de um coletivo")
  void deveCadastrarHistoriaNaLinhaTemporalERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID linhaTemporalId = UUID.randomUUID();
    UUID coletivoId = UUID.randomUUID();
    UUID historiaId = UUID.randomUUID();
    LocalDate dataHistoria = LocalDate.of(2026, 10, 15);

    HistoriaRequestDto requestDto = new HistoriaRequestDto(
      linhaTemporalId,
      "Primeiro Simpósio Acadêmico do Coletivo da Adalovelace",
      "Marco histórico de abertura das atividades do coletivo",
      dataHistoria
    );

    HistoriaResponseDto responseDto = new HistoriaResponseDto(
      historiaId,
      linhaTemporalId,
      coletivoId,
      "Primeiro Simpósio Acadêmico do Coletivo da Adalovelace",
      "Marco histórico de abertura das atividades do coletivo",
      dataHistoria,
      StatusAtivoInativo.ATIVO
    );

    when(historiaService.criar(any(HistoriaRequestDto.class))).thenReturn(responseDto);

    mockMvc.perform(post("/api/history")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(historiaId.toString()))
      .andExpect(jsonPath("$.linhaTemporalId").value(linhaTemporalId.toString()))
      .andExpect(jsonPath("$.coletivoId").value(coletivoId.toString()))
      .andExpect(jsonPath("$.nome").value("Primeiro Simpósio Acadêmico do Coletivo da Adalovelace"))
      .andExpect(jsonPath("$.statusAtivoInativo").value("ATIVO"));

    verify(historiaService, times(1)).criar(any(HistoriaRequestDto.class));
  }
}
