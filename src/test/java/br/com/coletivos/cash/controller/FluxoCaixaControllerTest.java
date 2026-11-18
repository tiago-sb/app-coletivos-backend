package br.com.coletivos.cash.controller;
import br.com.coletivos.cash.service.FluxoCaixaService;
import br.com.coletivos.config.WebMvcTestSecurityConfig;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FluxoCaixaController.class)
@Import(WebMvcTestSecurityConfig.class)
class FluxoCaixaControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private FluxoCaixaService fluxoCaixaService;

  @Test
  @DisplayName("TI09 - Restrição de acesso ao fluxo de caixa do coletivo")
  void deveBloquearConsultaAoResumoFinanceiroSemAutenticacao() throws Exception {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();

    mockMvc.perform(get("/api/cashflow/coletivo/{coletivoId}/resumo", coletivoId)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().is4xxClientError());

    verify(fluxoCaixaService, never()).obterResumoFinanceiro(any());
  }
}