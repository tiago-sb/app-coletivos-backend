package br.com.coletivos.timeline.controller;

import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.timeline.dto.LinhaTemporalResponseDto;
import br.com.coletivos.timeline.service.LinhaTemporalService;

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

import java.util.UUID;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LinhaTemporalController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class LinhaTemporalControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private LinhaTemporalService linhaTemporalService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI13 - Listagem da linha do tempo por coletivo")
  void deveRetornarLinhaTemporalDoColetivoComSucesso() throws Exception {
    // valores mockados de forma aleatória
    UUID linhaTemporalId = UUID.randomUUID();
    UUID coletivoId = UUID.randomUUID();

    LinhaTemporalResponseDto responseDto = new LinhaTemporalResponseDto(
      linhaTemporalId,
      coletivoId,
      "Adalovelace"
    );

    when(linhaTemporalService.buscarPorColetivoId(coletivoId)).thenReturn(responseDto);

    mockMvc.perform(get("/api/timeline/coletivo/{coletivoId}", coletivoId)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(linhaTemporalId.toString()))
      .andExpect(jsonPath("$.coletivoId").value(coletivoId.toString()))
      .andExpect(jsonPath("$.nomeColetivo").value("Adalovelace"));

    verify(linhaTemporalService, times(1)).buscarPorColetivoId(coletivoId);
  }
}