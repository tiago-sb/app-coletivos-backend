package br.com.coletivos.palette.controller;

import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.palette.dto.ColorRequestDto;
import br.com.coletivos.palette.dto.ColorResponseDto;
import br.com.coletivos.palette.service.ColorService;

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

@WebMvcTest(ColorController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class ColorControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private ColorService colorService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI17 - Cadastro e associação de múltiplas cores a uma paleta via endpoint")
  void deveAssociarMultiplasCoresAUmaPaletaERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID paletaId = UUID.randomUUID();
    UUID cor1Id = UUID.randomUUID();
    UUID cor2Id = UUID.randomUUID();

    ColorRequestDto reqCor1 = new ColorRequestDto();
    reqCor1.setNome("Azul Institucional");
    reqCor1.setHex("#1E3A8A");

    ColorRequestDto reqCor2 = new ColorRequestDto();
    reqCor2.setNome("Amarelo Destaque");
    reqCor2.setHex("#F59E0B");

    ColorResponseDto respCor1 = new ColorResponseDto();
    respCor1.setId(cor1Id);
    respCor1.setNome("Azul Institucional");
    respCor1.setHex("#1E3A8A");
    respCor1.setPaletaId(paletaId);

    ColorResponseDto respCor2 = new ColorResponseDto();
    respCor2.setId(cor2Id);
    respCor2.setNome("Amarelo Destaque");
    respCor2.setHex("#F59E0B");
    respCor2.setPaletaId(paletaId);

    when(colorService.criar(eq(paletaId), any(ColorRequestDto.class)))
      .thenReturn(respCor1)
      .thenReturn(respCor2);

    mockMvc.perform(post("/api/color")
        .param("paletaId", paletaId.toString())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(reqCor1)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(cor1Id.toString()))
      .andExpect(jsonPath("$.nome").value("Azul Institucional"))
      .andExpect(jsonPath("$.hex").value("#1E3A8A"))
      .andExpect(jsonPath("$.paletaId").value(paletaId.toString()));

    mockMvc.perform(post("/api/color")
        .param("paletaId", paletaId.toString())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(reqCor2)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(cor2Id.toString()))
      .andExpect(jsonPath("$.nome").value("Amarelo Destaque"))
      .andExpect(jsonPath("$.hex").value("#F59E0B"))
      .andExpect(jsonPath("$.paletaId").value(paletaId.toString()));

    verify(colorService, times(2)).criar(eq(paletaId), any(ColorRequestDto.class));
  }
}
