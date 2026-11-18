package br.com.coletivos.member.controller;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.config.WebMvcTestSecurityConfig;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.service.MembroService;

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
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MembroController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class MembroControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private MembroService membroService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI03 - Cadastro de membro via API com retorno 201 Created")
  void deveCadastrarMembroViaEndpointERetornarStatus201() throws Exception {
    // valores mockados de forma aleatória
    UUID membroGeradoId = UUID.randomUUID();

    Membro membroEntrada = new Membro();
    membroEntrada.setNome("Usuário Teste");
    membroEntrada.setMatricula("11111111");
    membroEntrada.setCpf("11111111111");
    membroEntrada.setEmail("usuario_teste@gmail.com");
    membroEntrada.setSenha("senha_teste_usuario");
    membroEntrada.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    Membro membroSalvo = new Membro();
    membroSalvo.setMembroId(membroGeradoId);
    membroSalvo.setNome("Usuário Teste");
    membroSalvo.setMatricula("11111111");
    membroSalvo.setCpf("11111111111");
    membroSalvo.setEmail("usuario_teste@gmail.com");
    membroSalvo.setSenha("senha_teste_usuario_criptografada");
    membroSalvo.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(membroService.salvar(any(Membro.class))).thenReturn(membroSalvo);

    mockMvc.perform(post("/api/membros")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(membroEntrada)))
      .andExpect(status().isCreated())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.membroId").value(membroGeradoId.toString()))
      .andExpect(jsonPath("$.nome").value("Usuário Teste"))
      .andExpect(jsonPath("$.matricula").value("11111111"))
      .andExpect(jsonPath("$.email").value("usuario_teste@gmail.com"))
      .andExpect(jsonPath("$.statusAtivoInativo").value("ATIVO"));
  }
}