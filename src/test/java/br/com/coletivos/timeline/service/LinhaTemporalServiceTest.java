package br.com.coletivos.timeline.service;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.timeline.dto.LinhaTemporalRequestDto;
import br.com.coletivos.timeline.dto.LinhaTemporalResponseDto;
import br.com.coletivos.timeline.model.LinhaTemporal;
import br.com.coletivos.timeline.repository.LinhaTemporalRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LinhaTemporalServiceTest {

  @Mock
  private LinhaTemporalRepository linhaTemporalRepository;

  @Mock
  private ColetivoRepository coletivoRepository;

  @InjectMocks
  private LinhaTemporalService linhaTemporalService;

  @Test
  @DisplayName("TU22 - Criar linha temporal com sucesso")
  void deveCriarLinhaTemporalComSucessoQuandoDadosForemValidos() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID linhaTemporalGeradaId = UUID.randomUUID();

    LinhaTemporalRequestDto dto = new LinhaTemporalRequestDto(coletivoId);

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("Coletivo de Pesquisa");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(linhaTemporalRepository.existsByColetivoId(coletivoId)).thenReturn(false);
    when(linhaTemporalRepository.save(any(LinhaTemporal.class))).thenAnswer(invocation -> {
      LinhaTemporal salva = invocation.getArgument(0);
      salva.setId(linhaTemporalGeradaId);
      return salva;
    });

    LinhaTemporalResponseDto response = linhaTemporalService.criar(dto);

    assertNotNull(response);
    assertEquals(linhaTemporalGeradaId, response.id());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals("Coletivo de Pesquisa", response.nomeColetivo());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(linhaTemporalRepository, times(1)).existsByColetivoId(coletivoId);
    verify(linhaTemporalRepository, times(1)).save(any(LinhaTemporal.class));
  }
}