package br.com.coletivos.auth.service;

import br.com.coletivos.affiliation.repository.FiliacaoRepository;
import br.com.coletivos.auth.dto.FiliacaoResumoDto;
import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.MembroLogadoDto;
import br.com.coletivos.auth.dto.RefreshRequestDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.auth.dto.VinculoDetalhadoDto;
import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.permission.repository.PermissaoRepository;
import br.com.coletivos.term.repository.VigenciaRepository;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;
  private final MembroRepository membroRepository;
  private final FiliacaoRepository filiacaoRepository;
  private final VinculoRepository vinculoRepository;
  private final VigenciaRepository vigenciaRepository;
  private final PermissaoRepository permissaoRepository;

  public AuthService(AuthenticationManager authenticationManager, JwtService jwtService,
    MembroRepository membroRepository, FiliacaoRepository filiacaoRepository,
    VinculoRepository vinculoRepository, VigenciaRepository vigenciaRepository,
    PermissaoRepository permissaoRepository) {
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
    this.membroRepository = membroRepository;
    this.filiacaoRepository = filiacaoRepository;
    this.vinculoRepository = vinculoRepository;
    this.vigenciaRepository = vigenciaRepository;
    this.permissaoRepository = permissaoRepository;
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

    var filiacoes = filiacaoRepository.findByMembroId(membro.getMembroId())
      .stream()
      .map(f -> new FiliacaoResumoDto(
        f.getColetivo().getId(),
        f.getColetivo().getNome(),
        f.getStatusAtivoInativo().name()
      ))
      .toList();

    var vinculos = vinculoRepository.findByMembroIdCustom(membro.getMembroId())
      .stream()
      .map(v -> {
        var vigencias = vigenciaRepository.findByVinculoId(v.getId());

        List<String> papeis = vigencias.stream()
          .map(vig -> vig.getPapel().getNome())
          .distinct()
          .toList();

        List<String> permissoes = permissaoRepository.buscarPermissoesPorVinculoId(v.getId())
          .stream()
          .map(Permissao::getNome)
          .distinct()
          .toList();

        return new VinculoDetalhadoDto(
          v.getId(),
          v.getGrupo().getId(),
          v.getGrupo().getNome(),
          v.getGrupo().getColetivo().getId(),
          v.getGrupo().getColetivo().getNome(),
          papeis,
          permissoes
        );
      })
      .toList();
    
    var membroLogadoDto = new MembroLogadoDto(
      membro.getMembroId(),
      membro.getNome(),
      membro.getEmail(),
      membro.getMatricula(),
      filiacoes,
      vinculos
    );

    return new TokenResponseDto(
      accessToken, 
      refreshToken, 
      "Bearer", 
      membroLogadoDto
    );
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

    // Mapeia as filiações da mesma forma que no autenticar
    var filiacoes = filiacaoRepository.findByMembroId(membro.getMembroId())
      .stream()
      .map(f -> new FiliacaoResumoDto(
        f.getColetivo().getId(),
        f.getColetivo().getNome(),
        f.getStatusAtivoInativo().name()
      ))
      .toList();

    // Mapeia os vínculos detalhados da mesma forma que no autenticar
    var vinculos = vinculoRepository.findByMembroIdCustom(membro.getMembroId())
      .stream()
      .map(v -> {
        var vigencias = vigenciaRepository.findByVinculoId(v.getId());

        List<String> papeis = vigencias.stream()
          .map(vig -> vig.getPapel().getNome())
          .distinct()
          .toList();

        List<String> permissoes = permissaoRepository.buscarPermissoesPorVinculoId(v.getId())
          .stream()
          .map(Permissao::getNome)
          .distinct()
          .toList();

        return new VinculoDetalhadoDto(
          v.getId(),
          v.getGrupo().getId(),
          v.getGrupo().getNome(),
          v.getGrupo().getColetivo().getId(),
          v.getGrupo().getColetivo().getNome(),
          papeis,
          permissoes
        );
      })
      .toList();

    var membroLogadoDto = new MembroLogadoDto(
      membro.getMembroId(),
      membro.getNome(),
      membro.getEmail(),
      membro.getMatricula(),
      filiacoes,
      vinculos
    );

    return new TokenResponseDto(
      novoAccessToken, 
      novoRefreshToken, 
      "Bearer", 
      membroLogadoDto
    );
  }
}