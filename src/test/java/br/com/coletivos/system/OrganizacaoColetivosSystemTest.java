package br.com.coletivos.system;

import br.com.coletivos.affiliation.dto.FiliacaoDto;
import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.bond.dto.VinculoDto;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.model.Membro;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class OrganizacaoColetivosSystemTest extends BaseSystemTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  @DisplayName("TS03 - Ciclo completo de admissão de membro e vínculo a grupo")
  void deveExecutarCicloCompletoDeAdmissaoFiliacaoEVinculoAGrupo() throws Exception { 
    // Parte 01: Cadastrar membro e obter token JWT de autenticação
    Membro novoMembro = new Membro();
    novoMembro.setNome("Usuário teste");
    novoMembro.setMatricula("111111111");
    novoMembro.setCpf("11122233344");
    novoMembro.setEmail("usuario.teste@gmail.com");
    novoMembro.setSenha("senha_teste_usuario");
    novoMembro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    MvcResult membroResult = mockMvc.perform(post("/api/membros")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(novoMembro)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID membroId = UUID.fromString(
      objectMapper.readTree(membroResult.getResponse().getContentAsString()).get("membroId").asText()
    );

    MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(
          new LoginRequestDto("usuario.teste@gmail.com", "senha_teste_usuario")
        )))
      .andExpect(status().isOk())
      .andReturn();

    String accessToken = objectMapper.readTree(loginResult.getResponse().getContentAsString())
      .get("accessToken").asText();
    String bearerToken = "Bearer " + accessToken;

    // Parte 02: Criar um coletivo (POST /api/coletivos)
    Map<String, Object> coletivoPayload = new HashMap<>();
    coletivoPayload.put("nome", "AdaLovalace");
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

    // Parte 03: Criar um grupo vinculado ao coletivo (POST /api/grupos)
    Map<String, Object> grupoPayload = Map.of(
      "coletivoId", coletivoId,
      "nome", "Grupo de Pesquisa",
      "descricao", "Equipe responsável pelas pesquisas",
      "statusAtivoInativo", StatusAtivoInativo.ATIVO
    );

    MvcResult grupoResult = mockMvc.perform(post("/api/grupos")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(grupoPayload)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID grupoId = UUID.fromString(
      objectMapper.readTree(grupoResult.getResponse().getContentAsString()).get("id").asText()
    );

    // Parte 4: Registrar a filiação do membro ao coletivo (POST /api/filiacoes)
    LocalDate dataEntrada = LocalDate.of(2026, 11, 16);
    FiliacaoDto filiacaoDto = new FiliacaoDto(
      membroId,
      coletivoId,
      dataEntrada,
      null,
      StatusAtivoInativo.ATIVO
    );

    mockMvc.perform(post("/api/filiacoes")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(filiacaoDto)))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.statusAtivoInativo").value("ATIVO"));

    // Parte 05: Vincular o membro ao grupo com vigência ativa (POST /api/vinculos)
    VinculoDto vinculoDto = new VinculoDto(
      membroId,
      grupoId,
      dataEntrada,
      null,
      StatusAtivoInativo.ATIVO
    );

    mockMvc.perform(post("/api/vinculos")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(vinculoDto)))
      .andExpect(status().isCreated());

    // Parte 6: Consultar os detalhes do membro e validar filiação e vínculo
    mockMvc.perform(get("/api/membros/{id}", membroId)
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.membroId").value(membroId.toString()))
      .andExpect(jsonPath("$.nome").value("Usuário teste"));

    mockMvc.perform(get("/api/vinculos/membro/{membroId}", membroId)
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.length()").value(1))
      .andExpect(jsonPath("$[0].statusAtivoInativo").value("ATIVO"));
  }
}