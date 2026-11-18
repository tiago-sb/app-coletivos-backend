package br.com.coletivos.bond.controller;

import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.service.VinculoService;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.member.model.Membro;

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
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(VinculoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class VinculoControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private VinculoService vinculoService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI04 - Consulta de vínculos ativos por membro")
  void deveRetornarApenasVinculosPertencentesAoMembroInformado() throws Exception {
    // valores mockados de forma aleatória
    UUID membroId = UUID.randomUUID();
    UUID vinculoId = UUID.randomUUID();
    UUID grupoId = UUID.randomUUID();

    Membro membro = new Membro();
    membro.setMembroId(membroId);
    membro.setNome("Usuário Teste");

    Grupo grupo = new Grupo();
    grupo.setId(grupoId);
    grupo.setNome("Clube do Livro");

    Vinculo vinculo = new Vinculo();
    vinculo.setId(vinculoId);
    vinculo.setMembro(membro);
    vinculo.setGrupo(grupo);
    vinculo.setDataInicio(LocalDate.of(2026, 3, 1));
    vinculo.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(vinculoService.listarPorMembro(membroId)).thenReturn(List.of(vinculo));

    mockMvc.perform(get("/api/vinculos/membro/{membroId}", membroId)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.length()").value(1))
      .andExpect(jsonPath("$[0].id").value(vinculoId.toString()))
      .andExpect(jsonPath("$[0].statusAtivoInativo").value("ATIVO"));

    verify(vinculoService, times(1)).listarPorMembro(membroId);
  }
}