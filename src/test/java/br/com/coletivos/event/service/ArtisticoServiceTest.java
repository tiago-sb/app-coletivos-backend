package br.com.coletivos.event.service;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.event.dto.ArtistaDto;
import br.com.coletivos.event.dto.CriarArtisticoDto;
import br.com.coletivos.event.model.Artistico;
import br.com.coletivos.event.repository.ArtisticoRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ArtisticoServiceTest {

  @Mock
  private ArtisticoRepository artisticoRepository;

  @InjectMocks
  private ArtisticoService artisticoService;

  @Test
  @DisplayName("TU19 - Criar evento artístico com sucesso")
  void deveCriarEventoArtisticoComSucessoQuandoDadosForemValidos() {
    // valores mockados de forma aleatória
    UUID artisticoGeradoId = UUID.randomUUID();
    UUID grupoOrigemId = UUID.randomUUID(), grupoAlvoId = grupoOrigemId;
    UUID papelOrigemId = UUID.randomUUID(), papelAlvoId = papelOrigemId;
    LocalDate data = LocalDate.of(2026, 11, 25);
    List<ArtistaDto> artistasComId = List.of(new ArtistaDto("Banda Local", UUID.randomUUID()));

    CriarArtisticoDto dto = new CriarArtisticoDto(
      "Evento Artístico UESB",
      "Apresentações musicais e poesia",
      "Auditório I do LUizão",
      data,
      data,
      LocalTime.of(18, 0),
      LocalTime.of(21, 0),
      "coletivos.uesb.br/sarau",
      150,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      grupoOrigemId,
      papelOrigemId,
      grupoAlvoId,
      papelAlvoId,
      artistasComId
    );

    when(artisticoRepository.save(any(Artistico.class))).thenAnswer(invocation -> {
      Artistico salvo = invocation.getArgument(0);
      salvo.setId(artisticoGeradoId);
      return salvo;
    });

    Artistico resultado = artisticoService.criar(dto);

    assertNotNull(resultado);
    assertEquals(artisticoGeradoId, resultado.getId());
    assertEquals("Evento Artístico UESB", resultado.getNome());
    assertEquals(150, resultado.getQuantidadeInscricoes());
    assertNotNull(resultado.getArtistas());
    assertEquals(1, resultado.getArtistas().size());
    assertEquals("Banda Local", resultado.getArtistas().get(0).getNomeArtista());

    verify(artisticoRepository, times(1)).save(any(Artistico.class));
  }
}