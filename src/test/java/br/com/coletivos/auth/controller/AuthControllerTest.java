package br.com.coletivos.auth.controller;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.MembroLogadoDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.auth.service.AuthService;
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
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(WebMvcTestSecurityConfig.class)
class AuthControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockitoBean
  private AuthService authService;

  @MockitoBean
  private JwtService jwtService;

  @MockitoBean
  private UserDetailsService userDetailsService;

  @Test
  @DisplayName("TI01 - Autenticação via endpoint com credenciais válidas")
  void deveRetornarStatus200ETokensJwtQuandoCredenciaisForemValidas() throws Exception {
    // valores mockados de forma aleatória
    UUID membroId = UUID.randomUUID();

    String accessToken = UUID.randomUUID().toString();
    String refreshToken = UUID.randomUUID().toString();

    LoginRequestDto loginRequest = new LoginRequestDto(
      "usuario.teste@gmail.com",
      "senha_teste_usuario"
    );

    MembroLogadoDto membroDto = new MembroLogadoDto(
      membroId,
      "Usuário Teste",
      "usuario.teste@gmail.com",
      "111",
      List.of(),
      List.of()
    );

    TokenResponseDto tokenResponse = new TokenResponseDto(
      accessToken,
      refreshToken,
      "Bearer",
      membroDto
    );

    when(authService.autenticar(any(LoginRequestDto.class)))
      .thenReturn(tokenResponse);

    mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(loginRequest)))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
      .andExpect(jsonPath("$.accessToken").value(accessToken))
      .andExpect(jsonPath("$.refreshToken").value(refreshToken))
      .andExpect(jsonPath("$.tipo").value("Bearer"))
      .andExpect(jsonPath("$.membro.nome").value("Usuário Teste"))
      .andExpect(jsonPath("$.membro.email").value("usuario.teste@gmail.com"))
      .andExpect(jsonPath("$.membro.matricula").value("111"));
  }

  @Test
  @DisplayName("TI02 - Bloqueio de login com credenciais inválidas ou mal formatadas")
  void deveRetornarErro4xxQuandoCredenciaisForemInvalidasOuNulas() throws Exception {
    // valores mockados de forma aleatória
    LoginRequestDto loginInvalido = new LoginRequestDto("", null);

    when(authService.autenticar(any(LoginRequestDto.class)))
      .thenThrow(new BadCredentialsException("Credenciais inválidas"));

    mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(loginInvalido)))
      .andExpect(status().is4xxClientError());
  }
}