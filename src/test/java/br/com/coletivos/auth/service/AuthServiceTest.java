package br.com.coletivos.auth.service;

import br.com.coletivos.affiliation.model.Filiacao;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.affiliation.repository.FiliacaoRepository;
import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.RefreshRequestDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.permission.repository.PermissaoRepository;
import br.com.coletivos.term.model.Vigencia;
import br.com.coletivos.term.repository.VigenciaRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

  @Mock
  private AuthenticationManager authenticationManager;

  @Mock
  private JwtService jwtService;

  @Mock
  private MembroRepository membroRepository;

  @Mock
  private FiliacaoRepository filiacaoRepository;

  @Mock
  private VinculoRepository vinculoRepository;

  @Mock
  private VigenciaRepository vigenciaRepository;

  @Mock
  private PermissaoRepository permissaoRepository;

  @InjectMocks
  private AuthService authService;

  @Test
  @DisplayName("TU01 - Autenticação realizada com sucesso")
  void deveAutenticarMembroComSucessoQuandoCredenciaisForemValidas() {
    // valores mockados de forma aleatória
    UUID membroId = UUID.randomUUID();
    UUID coletivoId = UUID.randomUUID();
    UUID grupoId = UUID.randomUUID();
    UUID vinculoId = UUID.randomUUID();

    String email = "usuario_teste@gmail.com";
    String senha = "senha_teste_usuario";
    LoginRequestDto loginDto = new LoginRequestDto(email, senha);

    User userDetails = (User) User.builder()
      .username(email)
      .password("senha_teste_usuario_criptografada")
      .authorities("ROLE_USER")
      .build();

    Authentication authentication = mock(Authentication.class);
    when(authentication.getPrincipal()).thenReturn(userDetails);
    when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
      .thenReturn(authentication);

    Membro membro = new Membro();
    membro.setMembroId(membroId);
    membro.setNome("Usuário Teste");
    membro.setEmail(email);
    membro.setMatricula("11111111");
    when(membroRepository.findByEmail(email)).thenReturn(Optional.of(membro));

    when(jwtService.gerarToken(userDetails)).thenReturn("access-token-jwt");
    when(jwtService.gerarRefreshToken(userDetails)).thenReturn("refresh-token-jwt");

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("Coletivo de Computação da UESB");

    Filiacao filiacao = new Filiacao();
    filiacao.setColetivo(coletivo);
    filiacao.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);
    when(filiacaoRepository.findByMembroId(membroId)).thenReturn(List.of(filiacao));

    Grupo grupo = new Grupo();
    grupo.setId(grupoId);
    grupo.setNome("Grupo de Pesquisa");
    grupo.setColetivo(coletivo);

    Vinculo vinculo = new Vinculo();
    vinculo.setId(vinculoId);
    vinculo.setGrupo(grupo);
    when(vinculoRepository.findByMembroIdCustom(membroId)).thenReturn(List.of(vinculo));

    Paper papel = new Paper();
    papel.setNome("COORDENADOR");

    Vigencia vigencia = new Vigencia();
    vigencia.setPapel(papel);
    when(vigenciaRepository.findByVinculoId(vinculoId)).thenReturn(List.of(vigencia));

    Permissao permissao = new Permissao();
    permissao.setNome("CRIAR_EVENTO");
    when(permissaoRepository.buscarPermissoesPorVinculoId(vinculoId)).thenReturn(List.of(permissao));

    TokenResponseDto response = authService.autenticar(loginDto);

    assertNotNull(response);
    assertEquals("access-token-jwt", response.accessToken());
    assertEquals("refresh-token-jwt", response.refreshToken());
    assertEquals("Bearer", response.tipo());
    assertEquals(email, response.membro().email());

    // apenas uma filiação esperada
    assertEquals(1, response.membro().filiacoes().size());
    // apenas um vinculo esperado
    assertEquals(1, response.membro().vinculos().size());
    // espera que seja COORDENADOR 
    assertEquals("COORDENADOR", response.membro().vinculos().get(0).papeis().get(0));
    // espera que tenha permissão de CRIAR_EVENTO
    assertEquals("CRIAR_EVENTO", response.membro().vinculos().get(0).permissoes().get(0));

    verify(authenticationManager, times(1)).authenticate(any());
    verify(jwtService, times(1)).gerarToken(userDetails);
  }

  @Test
  @DisplayName("TU02 - Autenticação com credenciais inválidas")
  void deveImpedirAutenticacaoQuandoCredenciaisForemInvalidas() {
    LoginRequestDto loginDto = new LoginRequestDto("usuario_teste@gmail.com", "senha_teste_usuario");

    when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
      .thenThrow(new BadCredentialsException("Credenciais inválidas"));

    assertThrows(BadCredentialsException.class, () -> authService.autenticar(loginDto));

    verify(membroRepository, never()).findByEmail(any());
    verify(jwtService, never()).gerarToken(any());
    verify(jwtService, never()).gerarRefreshToken(any());
  }

  @Test
  @DisplayName("TU03 - Renovação dos tokens com sucesso")
  void deveRenovarTokensComSucessoUtilizandoRefreshTokenValido() {
    // valores mockados de forma aleatória
    UUID membroId = UUID.randomUUID();

    String refreshTokenAntigo = "refresh_token_antigo";
    String email = "usuario_teste@gmail.com";
    RefreshRequestDto refreshDto = new RefreshRequestDto(refreshTokenAntigo);

    when(jwtService.extrairLogin(refreshTokenAntigo)).thenReturn(email);

    Membro membro = new Membro();
    membro.setMembroId(membroId);
    membro.setNome("Usuário Teste");
    membro.setEmail(email);
    membro.setSenha("senha_teste_usuario_criptografada");
    membro.setMatricula("11111111");
    when(membroRepository.findByEmail(email)).thenReturn(Optional.of(membro));

    when(jwtService.gerarToken(any(User.class))).thenReturn("novo-access-token");
    when(jwtService.gerarRefreshToken(any(User.class))).thenReturn("novo-refresh-token");

    // Retornando listas vazias para focar a asserção na renovação dos tokens
    when(filiacaoRepository.findByMembroId(membroId)).thenReturn(List.of());
    when(vinculoRepository.findByMembroIdCustom(membroId)).thenReturn(List.of());

    TokenResponseDto response = authService.refreshToken(refreshDto);
    
    // verifica se a resposta não é null
    assertNotNull(response);
    assertEquals("novo-access-token", response.accessToken());
    assertEquals("novo-refresh-token", response.refreshToken());
    assertEquals(email, response.membro().email());

    verify(jwtService, times(1)).extrairLogin(refreshTokenAntigo);
    verify(jwtService, times(1)).gerarToken(any(User.class));
    verify(jwtService, times(1)).gerarRefreshToken(any(User.class));
  }
}