package br.com.coletivos.system;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaComprovanteRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaRequestDto;
import br.com.coletivos.common.model.CategoriaMovimentacao;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FinanceiroSystemTest extends BaseSystemTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private MembroRepository membroRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  private UUID membroId;
  private String bearerToken;

  @BeforeEach
  void configurarAmbienteEAutenticar() throws Exception {
    Membro membro = new Membro();
    membro.setMembroId(UUID.randomUUID());
    membro.setNome("Usuário teste");
    membro.setMatricula("111111111");
    membro.setCpf("11111111111");
    membro.setEmail("usuario.teste@gmail.com");
    membro.setSenha(passwordEncoder.encode("senha_teste_usuario"));
    membro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    Membro membroSalvo = membroRepository.save(membro);
    this.membroId = membroSalvo.getMembroId();

    MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
      .contentType(MediaType.APPLICATION_JSON)
      .content(objectMapper.writeValueAsString(
        new LoginRequestDto("usuario.teste@gmail.com", "senha_teste_usuario")
      )))
      .andExpect(status().isOk()) 
      .andReturn();

    String accessToken = objectMapper.readTree(loginResult.getResponse().getContentAsString())
      .get("accessToken").asText();
    this.bearerToken = "Bearer " + accessToken;
  }

    @Test
    @DisplayName("TS04 - Fluxo de prestação de contas com comprovante anexo")
    void deveRegistrarMovimentacoesAnexarComprovanteERecuperarComSucesso() throws Exception {
      // Parte 01: Criar coletivo autenticado (POST /api/coletivos)
      Map<String, Object> coletivoPayload = new HashMap<>();
      coletivoPayload.put("nome", "AdaLovelace");
      coletivoPayload.put("descricao", "Coletivo acadêmico dos estudantes de Computação");
      coletivoPayload.put("dataInicio", LocalDate.of(2026, 12, 10));
      coletivoPayload.put("dataFim", null);
      coletivoPayload.put("statusAtivoInativo", StatusAtivoInativo.ATIVO);

      MvcResult coletivoResult = mockMvc.perform(post("/api/coletivos")
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(coletivoPayload)))
        .andExpect(status().isCreated())
        .andReturn();

      UUID coletivoId = UUID.fromString(
          objectMapper.readTree(coletivoResult.getResponse().getContentAsString()).get("id").asText()
      );

      // Parte 2: Registrar movimentação de ENTRADA (POST /api/cashflow)
      FluxoCaixaRequestDto entradaDto = new FluxoCaixaRequestDto(
        coletivoId,
        membroId,
        TipoMovimentacao.ENTRADA,
        CategoriaMovimentacao.EVENTO,
        "Arrecadação para evento interno",
        new BigDecimal("500.00"),
        LocalDate.of(2026, 11, 16),
        List.of()
      );

      mockMvc.perform(post("/api/cashflow")
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(entradaDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.tipo").value("ENTRADA"));

      // Parte 3: Registrar movimentação de SAÍDA (POST /api/cashflow)
      FluxoCaixaRequestDto saidaDto = new FluxoCaixaRequestDto(
        coletivoId,
        membroId,
        TipoMovimentacao.SAIDA,
        CategoriaMovimentacao.EVENTO,
        "Compra de materiais gráficos para evento",
        new BigDecimal("180.00"),
        LocalDate.of(2026, 11, 16),
        List.of()
      );

      MvcResult saidaResult = mockMvc.perform(post("/api/cashflow")
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(saidaDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.tipo").value("SAIDA"))
        .andReturn();

      UUID movimentacaoSaidaId = UUID.fromString(
        objectMapper.readTree(saidaResult.getResponse().getContentAsString()).get("id").asText()
      );

      // Parte 04: Anexar comprovante na movimentação de saída
      String urlComprovante = "coletivos.com/recibos/nf-grafica-2026.pdf";
      FluxoCaixaComprovanteRequestDto comprovanteDto = new FluxoCaixaComprovanteRequestDto(urlComprovante);

      mockMvc.perform(post("/api/cashflow/movement/{fluxoCaixaId}/comprovantes", movimentacaoSaidaId)
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(comprovanteDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.urlComprovante").value(urlComprovante));

      // Parte 05: Recuperar o comprovante anexado e validar o resumo financeiro
      mockMvc.perform(get("/api/cashflow/movement/{fluxoCaixaId}/comprovantes", movimentacaoSaidaId)
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].fluxoCaixaId").value(movimentacaoSaidaId.toString()))
        .andExpect(jsonPath("$[0].urlComprovante").value(urlComprovante));

      mockMvc.perform(get("/api/cashflow/coletivo/{coletivoId}/resumo", coletivoId)
          .header(HttpHeaders.AUTHORIZATION, bearerToken)
          .accept(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.totalEntradas").value(500.00))
        .andExpect(jsonPath("$.totalSaidas").value(180.00))
        .andExpect(jsonPath("$.saldoAtual").value(320.00));
    }
}