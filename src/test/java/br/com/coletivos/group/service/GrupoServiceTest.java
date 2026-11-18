package br.com.coletivos.group.service;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.service.ColetivoService;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.group.repository.GrupoRepository;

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
class GrupoServiceTest {

  @Mock
  private GrupoRepository grupoRepository;

  @Mock
  private ColetivoService coletivoService;

  @InjectMocks
  private GrupoService grupoService;

  @Test
  @DisplayName("TU11 - Busca de grupos por coletivo")
  void deveRecuperarGruposAssociadosAUmColetivoEspecifico() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);

    Grupo g1 = new Grupo();
    g1.setId(UUID.randomUUID());
    g1.setNome("Clube do Livro");
    g1.setColetivo(coletivo);

    Grupo g2 = new Grupo();
    g2.setId(UUID.randomUUID());
    g2.setNome("Grupo de Extensão");
    g2.setColetivo(coletivo);

    when(grupoRepository.findByColetivoId(coletivoId)).thenReturn(List.of(g1, g2));

    List<Grupo> grupos = grupoService.listarPorColetivo(coletivoId);

    assertNotNull(grupos);
    assertEquals(2, grupos.size());
    assertEquals("Clube do Livro", grupos.get(0).getNome());
    verify(grupoRepository, times(1)).findByColetivoId(coletivoId);
  }
}