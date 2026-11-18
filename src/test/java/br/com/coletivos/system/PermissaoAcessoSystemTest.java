package br.com.coletivos.system;

import br.com.coletivos.affiliation.dto.FiliacaoDto;
import br.com.coletivos.affiliation.service.FiliacaoService;
import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.bond.dto.VinculoDto;
import br.com.coletivos.bond.service.VinculoService;
import br.com.coletivos.collective.dto.ColetivoDto;
import br.com.coletivos.collective.service.ColetivoService;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.group.dto.GrupoDto;
import br.com.coletivos.group.service.GrupoService;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.term.dto.VigenciaDto;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PermissaoAcessoSystemTest extends BaseSystemTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private ColetivoService coletivoService;

  @Autowired
  private GrupoService grupoService;

  @Autowired
  private FiliacaoService filiacaoService;

  @Autowired
  private VinculoService vinculoService;

  private UUID grupoId;
  private UUID coletivoId;

  @BeforeEach
  void prepararAmbiente() {
    var coletivo = coletivoService.criar(new ColetivoDto(
      "Coletivo Teste " + UUID.randomUUID(),
      "Coletivo criado para validação de permissões e papéis",
      LocalDate.now(),
      null,
      StatusAtivoInativo.ATIVO
    ));
    this.coletivoId = coletivo.getId();

    var grupo = grupoService.criar(new GrupoDto(
      this.coletivoId,
      "Grupo Teste " + UUID.randomUUID(),
      "Grupo criado para geração de vínculo de teste",
      StatusAtivoInativo.ATIVO
    ));
    this.grupoId = grupo.getId();
  }

  @Test
  @WithMockUser(username = "admin@uesb.edu.br", authorities = {"ADMIN", "GERENCIAR_PERMISSOES", "GERENCIAR_PAPEIS"})
  @DisplayName("TS02 - Gestão de permissões e controle de acesso dinâmico")
  void deveCriarPapelEPermissoesAtribuirAoMembroEValidarAcesso() throws Exception {
    // Parte 01: Cadastrar o membro e gerar filiação + vínculo no grupo preparado
    Membro membro = new Membro();
    membro.setNome("Usuário teste");
    membro.setMatricula("111111111");
    membro.setCpf("11122233344");
    membro.setEmail("usuario.teste@gmail.com");
    membro.setSenha("senha_teste_usuario");
    membro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    MvcResult membroResult = mockMvc.perform(post("/api/membros")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(membro)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID membroId = UUID.fromString(
      objectMapper.readTree(membroResult.getResponse().getContentAsString())
        .get("membroId").asText()
    );

    filiacaoService.criar(new FiliacaoDto(
      membroId,
      this.coletivoId,
      LocalDate.now(),
      null,
      StatusAtivoInativo.ATIVO
    ));

    var vinculo = vinculoService.criar(new VinculoDto(
      membroId,
      this.grupoId,
      LocalDate.now(),
      null,
      StatusAtivoInativo.ATIVO
    ));

    // Parte 02: Criar uma nova permissão no sistema
    Map<String, Object> permissaoPayload = Map.of(
      "nome", "GERENCIAR_FINANCEIRO",
      "descricao", "Permite visualizar e lançar movimentações no fluxo de caixa"
    );

    MvcResult permissaoResult = mockMvc.perform(post("/api/permissoes")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(permissaoPayload)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID permissaoId = UUID.fromString(
      objectMapper.readTree(permissaoResult.getResponse().getContentAsString())
        .get("id").asText()
    );

    // Parte 03: Criar um novo papel contendo a permissão criada
    Map<String, Object> papelPayload = Map.of(
      "nome", "TESOUREIRO_COLETIVO",
      "descricao", "Responsável pela gestão financeira do coletivo",
      "permissoes", List.of(Map.of("id", permissaoId))
    );

    MvcResult papelResult = mockMvc.perform(post("/api/papeis")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(papelPayload)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID papelId = UUID.fromString(
      objectMapper.readTree(papelResult.getResponse().getContentAsString())
        .get("id").asText()
    );

    // Parte 04: Atribuir o papel ao vínculo do membro via Vigência
    VigenciaDto vigenciaDto = new VigenciaDto(
      vinculo.getId(),
      papelId,
      LocalDate.now(),
      null,
      StatusAtivoInativo.ATIVO
    );

    mockMvc.perform(post("/api/vigencias")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(vigenciaDto)))
      .andExpect(status().isCreated());

    // Parte 05: Autenticar com o membro e validar se ele recebeu o papel, a permissão e o acesso
    LoginRequestDto loginRequest = new LoginRequestDto(
      "usuario.teste@gmail.com",
      "senha_teste_usuario"
    );

    MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(loginRequest)))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.accessToken").isNotEmpty())
      .andExpect(jsonPath("$.membro.vinculos[0].papeis[0]").value("TESOUREIRO_COLETIVO"))
      .andExpect(jsonPath("$.membro.vinculos[0].permissoes[0]").value("GERENCIAR_FINANCEIRO"))
      .andReturn();

    JsonNode loginJson = objectMapper.readTree(loginResult.getResponse().getContentAsString());
    String accessToken = loginJson.get("accessToken").asText();

    mockMvc.perform(get("/api/membros/{id}", membroId)
        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.membroId").value(membroId.toString()));

    assertFalse(accessToken.isBlank());
  }
}