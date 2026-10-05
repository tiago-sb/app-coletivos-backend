package br.com.coletivos.core.config;

import net.datafaker.Faker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Locale;

@Configuration
@Profile("dev")
public class SeedDataFakerConfig {

  @Bean
  public Faker faker() {
    return new Faker(new Locale("pt", "BR"));
  }
}