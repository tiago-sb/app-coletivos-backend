package br.com.coletivos.collective.service;

import br.com.coletivos.collective.repository.ColetivoRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.util.UUID;

// import static org.junit.jupiter.api.Assertions.*;
// import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ColetivoServiceTest {

  @Mock
  private ColetivoRepository coletivoRepository;

  @InjectMocks
  private ColetivoService coletivoService;

  @Test
  @DisplayName("TU12 - Busca de coletivo por ID inexistente")
  void deveLancarExcecaoAoBuscarColetivoPorIdInexistente() {
    // valores mockados de forma aleatória
    UUID idInexistente = UUID.randomUUID();
    when(coletivoRepository.findById(idInexistente)).thenReturn(Optional.empty());

    RuntimeException exception = assertThrows(
      RuntimeException.class,
      () -> coletivoService.buscarPorId(idInexistente)
    );

    assertEquals("Coletivo não encontrado com o ID: " + idInexistente, exception.getMessage());
    verify(coletivoRepository, times(1)).findById(idInexistente);
  }
}