package br.com.coletivos.system;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.model.Membro;

import com.fasterxml.jackson.databind.JsonNode;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthSystemTest extends BaseSystemTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  @DisplayName("TS01 - Cadastro, autenticação de membro e uso de rota protegida")
  void deveCadastrarAutenticarEAcessarRotaProtegidaComSucesso() throws Exception {
    // Parte 01: Cadastrar um novo membro no sistema (POST /api/membros)
    Membro novoMembro = new Membro();
    novoMembro.setNome("Usuário teste");
    novoMembro.setMatricula("111111111");
    novoMembro.setCpf("11111111111");
    novoMembro.setEmail("usuario.teste@gmail.com");
    novoMembro.setSenha("senha_teste_usuario");
    novoMembro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    MvcResult cadastroResult = mockMvc.perform(post("/api/membros")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(novoMembro)))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.membroId").isNotEmpty())
      .andExpect(jsonPath("$.email").value("usuario.teste@gmail.com"))
      .andReturn();

    JsonNode cadastroJson = objectMapper.readTree(cadastroResult.getResponse().getContentAsString());
    String membroId = cadastroJson.get("membroId").asText();

    // Parte 02: Realizar login para obter os tokens JWT
    LoginRequestDto loginRequest = new LoginRequestDto(
      "usuario.teste@gmail.com",
      "senha_teste_usuario"
    );

    MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(loginRequest)))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.accessToken").isNotEmpty())
      .andExpect(jsonPath("$.refreshToken").isNotEmpty())
      .andReturn();

    JsonNode loginJson = objectMapper.readTree(loginResult.getResponse().getContentAsString());
    String accessToken = loginJson.get("accessToken").asText();

    assertNotNull(accessToken);
    assertFalse(accessToken.isBlank());

    // Parte 03: Acessar uma rota protegida utilizando o token JWT obtido
    mockMvc.perform(get("/api/membros/{id}", membroId)
        .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.membroId").value(membroId))
      .andExpect(jsonPath("$.nome").value("Usuário teste"))
      .andExpect(jsonPath("$.email").value("usuario.teste@gmail.com"));
  }
}