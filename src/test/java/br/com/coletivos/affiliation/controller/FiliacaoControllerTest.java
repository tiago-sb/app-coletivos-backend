package br.com.coletivos.affiliation.controller;

import br.com.coletivos.affiliation.dto.FiliacaoDto;
import br.com.coletivos.affiliation.model.Filiacao;
import br.com.coletivos.affiliation.service.FiliacaoService;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.model.Membro;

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

@WebMvcTest(FiliacaoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class FiliacaoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private FiliacaoService filiacaoService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI05 - Registro de filiação de membro")
  void deveRegistrarFiliacaoDeMembroERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID membroId = UUID.randomUUID();
    UUID coletivoId = UUID.randomUUID();
    UUID filiacaoGeradaId = UUID.randomUUID();
    LocalDate dataEntrada = LocalDate.of(2026, 11, 16);

    FiliacaoDto dto = new FiliacaoDto(
      membroId,
      coletivoId,
      dataEntrada,
      null,
      StatusAtivoInativo.ATIVO
    );

    Membro membro = new Membro();
    membro.setMembroId(membroId);
    membro.setNome("Usuário Teste");

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("AdaLovelace");

    Filiacao filiacaoSalva = new Filiacao();
    filiacaoSalva.setId(filiacaoGeradaId);
    filiacaoSalva.setMembro(membro);
    filiacaoSalva.setColetivo(coletivo);
    filiacaoSalva.setDataEntrada(dataEntrada);
    filiacaoSalva.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(filiacaoService.criar(any(FiliacaoDto.class))).thenReturn(filiacaoSalva);

    mockMvc.perform(post("/api/filiacoes")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(dto)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.id").value(filiacaoGeradaId.toString()))
      .andExpect(jsonPath("$.statusAtivoInativo").value("ATIVO"));

    verify(filiacaoService, times(1)).criar(any(FiliacaoDto.class));
  }
}
