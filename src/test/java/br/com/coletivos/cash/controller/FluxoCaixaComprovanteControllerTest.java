package br.com.coletivos.cash.controller;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaComprovanteResponseDto;
import br.com.coletivos.cash.service.FluxoCaixaComprovanteService;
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

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FluxoCaixaComprovanteController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class FluxoCaixaComprovanteControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private FluxoCaixaComprovanteService comprovanteService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI08 - Anexo de comprovante em movimentação financeira")
  void deveAnexarComprovanteEmMovimentacaoERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID fluxoCaixaId = UUID.randomUUID();
    UUID comprovanteId = UUID.randomUUID();
    String urlComprovante = "coletivos.com/recibos/comprovante-01.pdf";

    FluxoCaixaComprovanteRequestDto requestDto = new FluxoCaixaComprovanteRequestDto(urlComprovante);
    FluxoCaixaComprovanteResponseDto responseDto = new FluxoCaixaComprovanteResponseDto(
      comprovanteId,
      fluxoCaixaId,
      urlComprovante
    );

    when(comprovanteService.adicionarComprovante(eq(fluxoCaixaId), any(FluxoCaixaComprovanteRequestDto.class)))
      .thenReturn(responseDto);

    mockMvc.perform(post("/api/cashflow/movement/{fluxoCaixaId}/comprovantes", fluxoCaixaId)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(comprovanteId.toString()))
      .andExpect(jsonPath("$.fluxoCaixaId").value(fluxoCaixaId.toString()))
      .andExpect(jsonPath("$.urlComprovante").value(urlComprovante));

    verify(comprovanteService, times(1))
      .adicionarComprovante(eq(fluxoCaixaId), any(FluxoCaixaComprovanteRequestDto.class));
  }
}