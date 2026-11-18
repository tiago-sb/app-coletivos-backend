package br.com.coletivos.complaint.controller;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.complaint.dto.DenunciaImagemResponseDto;
import br.com.coletivos.complaint.dto.DenunciaRequestDto;
import br.com.coletivos.complaint.dto.DenunciaResponseDto;
import br.com.coletivos.complaint.service.DenunciaImagemService;
import br.com.coletivos.complaint.service.DenunciaService;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DenunciaController.class)
@Import(WebMvcTestSecurityConfig.class)
class DenunciaControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private DenunciaService denunciaService;

  @MockitoBean
  private DenunciaImagemService denunciaImagemService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @WithMockUser
  @DisplayName("TI14 - Submissão de denúncia com múltiplas imagens")
  void deveRegistrarDenunciaComMultiplasImagensERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID denunciaId = UUID.randomUUID();
    UUID img1Id = UUID.randomUUID();
    UUID img2Id = UUID.randomUUID();

    List<String> urls = List.of(
      "coletivos.com/denuncias/evidencia-1.jpg",
      "coletivos.com/denuncias/evidencia-2.jpg"
    );

    DenunciaRequestDto requestDto = new DenunciaRequestDto(
      "Problema no laboratório da UESB",
      "Infiltração de água próxima aos equipamentos",
      urls
    );

    DenunciaResponseDto responseDto = new DenunciaResponseDto(
      denunciaId,
      "Problema no laboratório da UESB",
        "Infiltração de água próxima aos equipamentos",
        LocalDateTime.now(),
        StatusAtivoInativo.ATIVO,
        List.of(
          new DenunciaImagemResponseDto(img1Id, denunciaId, urls.get(0)),
          new DenunciaImagemResponseDto(img2Id, denunciaId, urls.get(1))
        )
    );

    when(denunciaService.criar(any(DenunciaRequestDto.class))).thenReturn(responseDto);

    mockMvc.perform(post("/api/complaint")
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(denunciaId.toString()))
      .andExpect(jsonPath("$.titulo").value("Problema no laboratório da UESB"))
      .andExpect(jsonPath("$.imagens.length()").value(2))
      .andExpect(jsonPath("$.imagens[0].urlImagem").value(urls.get(0)))
      .andExpect(jsonPath("$.imagens[1].urlImagem").value(urls.get(1)));

    verify(denunciaService, times(1)).criar(any(DenunciaRequestDto.class));
  }

  @Test
  @DisplayName("TI15 - Bloqueio de leitura pública das denúncias registradas")
  void deveBloquearLeituraDeDenunciasSemTokenAutenticacao() throws Exception {
    mockMvc.perform(get("/api/complaint")
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().is4xxClientError());

    verify(denunciaService, never()).listarTodasAtivas();
  }
}