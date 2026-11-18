package br.com.coletivos.timeline.service;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.timeline.dto.HistoriaRequestDto;
import br.com.coletivos.timeline.dto.HistoriaResponseDto;
import br.com.coletivos.timeline.model.Historia;
import br.com.coletivos.timeline.model.LinhaTemporal;
import br.com.coletivos.timeline.repository.HistoriaRepository;
import br.com.coletivos.timeline.repository.LinhaTemporalRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HistoriaServiceTest {

  @Mock
  private HistoriaRepository historiaRepository;

  @Mock
  private LinhaTemporalRepository linhaTemporalRepository;

  @InjectMocks
  private HistoriaService historiaService;

  @Test
  @DisplayName("TU23 - Criar história com sucesso")
  void deveCriarHistoriaComSucessoQuandoDadosForemValidos() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID linhaTemporalId = UUID.randomUUID();
    UUID historiaGeradaId = UUID.randomUUID();
    LocalDate dataHistoria = LocalDate.of(2026, 10, 15);

    HistoriaRequestDto dto = new HistoriaRequestDto(
      linhaTemporalId,
      "Fundação do Coletivo",
      "Primeiro encontro oficial dos membros fundadores",
      dataHistoria
    );

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);

    LinhaTemporal linhaTemporal = new LinhaTemporal();
    linhaTemporal.setId(linhaTemporalId);
    linhaTemporal.setColetivo(coletivo);

    when(linhaTemporalRepository.findById(linhaTemporalId)).thenReturn(Optional.of(linhaTemporal));
    when(historiaRepository.save(any(Historia.class))).thenAnswer(invocation -> {
      Historia salva = invocation.getArgument(0);
      salva.setId(historiaGeradaId);
      return salva;
    });

    HistoriaResponseDto response = historiaService.criar(dto);

    assertNotNull(response);
    assertEquals(historiaGeradaId, response.id());
    assertEquals(linhaTemporalId, response.linhaTemporalId());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals("Fundação do Coletivo", response.nome());
    assertEquals(StatusAtivoInativo.ATIVO, response.statusAtivoInativo());

    verify(linhaTemporalRepository, times(1)).findById(linhaTemporalId);
    verify(historiaRepository, times(1)).save(any(Historia.class));
  }

  @Test
  @DisplayName("TU24 - Buscar história por ID com sucesso")
  void deveBuscarHistoriaAtivaPorIdComSucesso() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID linhaTemporalId = UUID.randomUUID();
    UUID historiaId = UUID.randomUUID();
    LocalDate dataHistoria = LocalDate.of(2026, 10, 20);

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);

    LinhaTemporal linhaTemporal = new LinhaTemporal();
    linhaTemporal.setId(linhaTemporalId);
    linhaTemporal.setColetivo(coletivo);

    Historia historia = new Historia();
    historia.setId(historiaId);
    historia.setLinhaTemporal(linhaTemporal);
    historia.setNome("AdaLovelace Week");
    historia.setDescricao("Apresentação musical");
    historia.setDataHistoria(dataHistoria);
    historia.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(historiaRepository.findByIdAndStatusAtivoInativo(historiaId, StatusAtivoInativo.ATIVO))
      .thenReturn(Optional.of(historia));

    HistoriaResponseDto response = historiaService.buscarPorId(historiaId);

    assertNotNull(response);
    assertEquals(historiaId, response.id());
    assertEquals("AdaLovelace Week", response.nome());
    assertEquals(StatusAtivoInativo.ATIVO, response.statusAtivoInativo());

    verify(historiaRepository, times(1))
      .findByIdAndStatusAtivoInativo(historiaId, StatusAtivoInativo.ATIVO);
  }
}