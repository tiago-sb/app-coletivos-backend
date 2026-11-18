package br.com.coletivos.art.controller;

import br.com.coletivos.art.dto.MaterialGraficoRequestDTO;
import br.com.coletivos.art.dto.MaterialGraficoResponseDTO;
import br.com.coletivos.art.service.MaterialGraficoService;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMaterialGrafico;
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

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MaterialGraficoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class MaterialGraficoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private MaterialGraficoService materialGraficoService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI18: Publicação de material gráfico associado a um coletivo específico")
  void deveCadastrarMaterialGraficoERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID materialId = UUID.randomUUID();

    MaterialGraficoRequestDTO requestDto = new MaterialGraficoRequestDTO(
      coletivoId,
      null,
      null,
      null,
      "Cartaz Semana Acadêmica",
      "Material oficial de divulgação do evento",
      TipoMaterialGrafico.BANNER,
      "PNG",
      "coletivos.com/artes/cartaz-semana.png",
      "coletivos.com/artes/cartaz-semana.psd"
    );

    MaterialGraficoResponseDTO responseDto = new MaterialGraficoResponseDTO(
      materialId,
      coletivoId,
      "Coletivo de Computação UESB",
      null,
      null,
      null,
      null,
      null,
      null,
      "Cartaz Semana Acadêmica",
      "Material oficial de divulgação do evento",
      TipoMaterialGrafico.BANNER,
      "PNG",
      "coletivos.com/artes/cartaz-semana.png",
      "coletivos.com/artes/cartaz-semana.psd",
      StatusAtivoInativo.ATIVO,
      LocalDateTime.now()
    );

    when(materialGraficoService.criar(any(MaterialGraficoRequestDTO.class))).thenReturn(responseDto);

    mockMvc.perform(post("/api/materiais-graficos")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(materialId.toString()))
      .andExpect(jsonPath("$.coletivoId").value(coletivoId.toString()))
      .andExpect(jsonPath("$.titulo").value("Cartaz Semana Acadêmica"))
      .andExpect(jsonPath("$.statusAtivoInativo").value("ATIVO"));

    verify(materialGraficoService, times(1)).criar(any(MaterialGraficoRequestDTO.class));
  }
}
