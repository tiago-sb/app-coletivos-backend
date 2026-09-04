package br.com.coletivos.auth.controller;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.auth.dto.RefreshRequestDto;
import br.com.coletivos.auth.dto.TokenResponseDto;
import br.com.coletivos.auth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticação", description = "Endpoints para login e autenticação de membros")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
      this.authService = authService;
  }

  @PostMapping("/login")
  @Operation(summary = "Realizar login", description = "Autentica o membro com e-mail e senha e retorna o token JWT.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
    @ApiResponse(responseCode = "403", description = "Credenciais inválidas")
  })
  public ResponseEntity<TokenResponseDto> login(@RequestBody LoginRequestDto dto) {
    TokenResponseDto tokenDto = authService.autenticar(dto);
    return ResponseEntity.ok(tokenDto);
  }

  @PostMapping("/refresh")
  @Operation(summary = "Atualizar token de acesso", description = "Gera um novo access token a partir de um refresh token válido.")
  public ResponseEntity<TokenResponseDto> refresh(@RequestBody RefreshRequestDto dto) {
    TokenResponseDto tokenDto = authService.refreshToken(dto);
    return ResponseEntity.ok(tokenDto);
  }
}