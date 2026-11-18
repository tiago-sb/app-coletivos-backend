package br.com.coletivos.bond.service;

import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.group.service.GrupoService;
import br.com.coletivos.member.repository.MembroRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class VinculoServiceTest {

  @Mock
  private VinculoRepository vinculoRepository;

  @Mock
  private MembroRepository membroRepository;

  @Mock
  private GrupoService grupoService;

  @InjectMocks
  private VinculoService vinculoService;

  @Test
  @DisplayName("TU10 - Listagem de todos os vínculos")
  void deveRecuperarTodosOsVinculosCadastrados() {
    // valores mockados de forma aleatória
    Vinculo v1 = new Vinculo();
    v1.setId(UUID.randomUUID());

    Vinculo v2 = new Vinculo();
    v2.setId(UUID.randomUUID());

    when(vinculoRepository.findAll()).thenReturn(List.of(v1, v2));

    List<Vinculo> resultado = vinculoService.listarTodos();

    assertNotNull(resultado);
    assertEquals(2, resultado.size());
    verify(vinculoRepository, times(1)).findAll();
  }
}