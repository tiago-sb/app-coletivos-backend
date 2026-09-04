package br.com.coletivos.core.security.jwt.config;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtService tokenService;
  private final MembroRepository membroRepository;

  public JwtAuthenticationFilter(JwtService tokenService, MembroRepository membroRepository) {
    this.tokenService = tokenService;
    this.membroRepository = membroRepository;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {

    var token = recuperarToken(request);

    if (token != null) {
      // Extrai o identificador (geralmente o e-mail) do token
      var subject = tokenService.extrairLogin(token);

      // Busca o membro no banco utilizando o repositório correto
      Membro membro = membroRepository.findByEmail(subject).orElse(null);

      if (membro != null) {
        var userDetails = new User(
            membro.getEmail(),
            membro.getSenha(),
            List.of(new SimpleGrantedAuthority("ROLE_USER")) // Temporário
        );

        var authentication = new UsernamePasswordAuthenticationToken(
            userDetails,
            null,
            userDetails.getAuthorities());

        SecurityContextHolder.getContext().setAuthentication(authentication);
      }
    }

    filterChain.doFilter(request, response);
  }

  private String recuperarToken(HttpServletRequest request) {
    var authorizationHeader = request.getHeader("Authorization");

    if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
      return authorizationHeader.replace("Bearer ", "");
    }

    return null;
  }
}