package br.com.coletivos.config;

import br.com.coletivos.core.security.jwt.service.JwtService;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.palette.service.PaletteService;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;


@TestConfiguration
public class WebMvcTestSecurityConfig {

  @Bean
  public MembroRepository membroRepository() {
    return Mockito.mock(MembroRepository.class);
  }

  @Bean
  public JwtService jwtService() {
    return Mockito.mock(JwtService.class);
  }

  @Bean
  public ObjectMapper objectMapper() {
    return new ObjectMapper().registerModule(new JavaTimeModule());
  }

  @Bean
  public PaletteService paletteService() {
    return Mockito.mock(PaletteService.class);
  }
}