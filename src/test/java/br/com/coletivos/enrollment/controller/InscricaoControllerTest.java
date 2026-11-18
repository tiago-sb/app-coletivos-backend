package br.com.coletivos.enrollment.controller;

import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.enrollment.dto.InscricaoExternoRequestDTO;
import br.com.coletivos.enrollment.dto.InscricaoResponseDTO;
import br.com.coletivos.enrollment.service.InscricaoService;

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

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InscricaoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class InscricaoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private InscricaoService inscricaoService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

   @Test
  @DisplayName("TI10 - Inscrição pública de participante externo em evento")
  void deveRegistrarInscricaoDeParticipanteExternoERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID eventoId = UUID.randomUUID();
    UUID inscricaoId = UUID.randomUUID();
    UUID inscreveId = UUID.randomUUID();

    InscricaoExternoRequestDTO requestDto = new InscricaoExternoRequestDTO(
      eventoId,
      "Usuário teste",
      "111111111",
      "111.111.111-11"
    );

    InscricaoResponseDTO responseDto = new InscricaoResponseDTO(
      inscricaoId,
      eventoId,
      "Evento Teste",
      "EXTERNO",
      null,          
      inscreveId,           
      "Usuário teste",
      "111.111.111-11",
      LocalDateTime.now() 
    );

    when(inscricaoService.inscreverExterno(any(InscricaoExternoRequestDTO.class)))
      .thenReturn(responseDto);

    mockMvc.perform(post("/api/enrollment/externos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.inscricaoId").value(inscricaoId.toString()))
      .andExpect(jsonPath("$.eventoId").value(eventoId.toString()))
      .andExpect(jsonPath("$.nomeParticipante").value("Usuário teste"));

    verify(inscricaoService, times(1)).inscreverExterno(any(InscricaoExternoRequestDTO.class));
  }
}