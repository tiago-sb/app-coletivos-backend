package br.com.coletivos.auth.service;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.RefreshRequestDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.repository.MembroRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;
  private final MembroRepository membroRepository;

  public AuthService(AuthenticationManager authenticationManager, JwtService jwtService,
      MembroRepository membroRepository) {
    this.authenticationManager = authenticationManager;
    this.jwtService = jwtService;
    this.membroRepository = membroRepository;
  }

  public TokenResponseDto autenticar(LoginRequestDto dto) {
    var authToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
    var authentication = authenticationManager.authenticate(authToken);

    var userDetails = (User) authentication.getPrincipal();
    var accessToken = jwtService.gerarToken(userDetails);
    var refreshToken = jwtService.gerarRefreshToken(userDetails);

    return new TokenResponseDto(accessToken, refreshToken, "Bearer");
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

    return new TokenResponseDto(novoAccessToken, novoRefreshToken, "Bearer");
  }
}