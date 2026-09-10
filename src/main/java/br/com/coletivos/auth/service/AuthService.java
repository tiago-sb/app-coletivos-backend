package br.com.coletivos.auth.service;

import br.com.coletivos.auth.dto.GrupoResumoDto;
import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.MembroLogadoDto;
import br.com.coletivos.auth.dto.RefreshRequestDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.group.repository.GrupoRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.term.repository.VigenciaRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;
  private final MembroRepository membroRepository;
  private final GrupoRepository grupoRepository;
  private final VigenciaRepository vigenciaRepository;

  public AuthService(AuthenticationManager authenticationManager, JwtService jwtService,
    MembroRepository membroRepository, GrupoRepository grupoRepository,
    VigenciaRepository vigenciaRepository) {
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
    this.membroRepository = membroRepository;
    this.grupoRepository = grupoRepository;
    this.vigenciaRepository = vigenciaRepository;
  }

  public TokenResponseDto autenticar(LoginRequestDto dto) {
    var authToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
    var authentication = authenticationManager.authenticate(authToken);

    // Obtém o usuário autenticado pelo Spring Security
    var userDetails = (User) authentication.getPrincipal();
    
    // Busca os dados completos do membro no banco usando o e-mail
    var membro = membroRepository.findByEmail(userDetails.getUsername())
        .orElseThrow(() -> new RuntimeException("Membro não encontrado"));

    // Gera os tokens JWT
    var accessToken = jwtService.gerarToken(userDetails);
    var refreshToken = jwtService.gerarRefreshToken(userDetails);

    // Mapeia os dados complementares (grupos, papéis, permissões) para os DTOs
    
    var gruposDto = grupoRepository.buscarGruposPorMembroId(membro.getMembroId())
        .stream()
        .map(g -> (GrupoResumoDto) new GrupoResumoDto(
        g.getId(),
        g.getNome(),
        g.getColetivo().getId(),
        g.getColetivo().getNome()
        ))
        .toList();
    
    var papeisDto = vigenciaRepository.buscarPapeisPorMembroId(membro.getMembroId())
    .stream()
    .map(Paper::getNome)
    .toList();
    
    var permissoesDto = vigenciaRepository.buscarPermissoesPorMembroId(membro.getMembroId())
    .stream()
    .map(Permissao::getNome)
    .toList();

    var membroLogadoDto = new MembroLogadoDto(
      membro.getMembroId(),
      membro.getNome(),
      membro.getEmail(),
      membro.getMatricula(),
      gruposDto,
      papeisDto,
      permissoesDto
    );

    return new TokenResponseDto(
      accessToken, 
      refreshToken, 
      "Bearer", 
      membroLogadoDto);
  }

  public TokenResponseDto refreshToken(RefreshRequestDto dto) {
    var email = jwtService.extrairLogin(dto.refreshToken());
    var membro = membroRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("Membro não encontrado"));

    var userDetails = User.builder()
        .username(membro.getEmail())
        .password(membro.getSenha())
        .authorities("ROLE_USER")
        .build();

    var novoAccessToken = jwtService.gerarToken(userDetails);
    var novoRefreshToken = jwtService.gerarRefreshToken(userDetails);

    var gruposDto = grupoRepository.buscarGruposPorMembroId(membro.getMembroId())
        .stream()
        .map(g -> (GrupoResumoDto) new GrupoResumoDto(
            g.getId(),
            g.getNome(),
            g.getColetivo().getId(),
            g.getColetivo().getNome()
        ))
        .toList();
    
    var papeisDto = vigenciaRepository.buscarPapeisPorMembroId(membro.getMembroId())
        .stream()
        .map(Paper::getNome)
        .toList();
    
    var permissoesDto = vigenciaRepository.buscarPermissoesPorMembroId(membro.getMembroId())
        .stream()
        .map(Permissao::getNome)
        .toList();

    var membroLogadoDto = new MembroLogadoDto(
        membro.getMembroId(),
        membro.getNome(),
        membro.getEmail(),
        membro.getMatricula(),
        gruposDto,
        papeisDto,
        permissoesDto
    );

    return new TokenResponseDto(
      novoAccessToken, 
      novoRefreshToken, 
      "Bearer", 
      membroLogadoDto);
  }
}