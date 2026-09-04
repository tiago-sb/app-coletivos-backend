package br.com.coletivos.core.security.jwt.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

@Service
public class JwtService {

  // Alinhado com a chave do seu application.properties: app.jwt.secret
  @Value("${app.jwt.secret}")
  private String secret;

  public String gerarToken(UserDetails usuario) {
    try {
      var algorithm = Algorithm.HMAC256(secret);

      return JWT.create()
          .withIssuer("coletivos-backend")
          .withSubject(usuario.getUsername())
          .withExpiresAt(dataExpiracao())
          .sign(algorithm);

    } catch (JWTCreationException exception) {
      throw new RuntimeException("Erro ao Gerar o Token.", exception);
    }
  }

  public String gerarRefreshToken(UserDetails usuario) {
    try {
      var algorithm = Algorithm.HMAC256(secret);

      return JWT.create()
          .withIssuer("coletivos-backend")
          .withSubject(usuario.getUsername())
          .withExpiresAt(Instant.now().plusSeconds(604800)) // 7 dias em segundos
          .sign(algorithm);

    } catch (JWTCreationException exception) {
      throw new RuntimeException("Erro ao Gerar o Refresh Token.", exception);
    }
  }

  public String extrairLogin(String token) {
    try {
      var algorithm = Algorithm.HMAC256(secret);

      return JWT.require(algorithm)
          .withIssuer("coletivos-backend")
          .build()
          .verify(token)
          .getSubject();
    } catch (JWTVerificationException exception) {
      throw new RuntimeException("Token Inválido ou Expirado.", exception);
    }
  }

  private Instant dataExpiracao() {
    return LocalDateTime.now()
        .plusHours(2)
        .toInstant(ZoneOffset.of("-03:00"));
  }
}