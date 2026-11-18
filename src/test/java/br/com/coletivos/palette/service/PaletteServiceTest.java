package br.com.coletivos.palette.service;

import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.palette.dto.PaletteRequestDto;
import br.com.coletivos.palette.dto.PaletteResponseDto;
import br.com.coletivos.palette.model.Palette;
import br.com.coletivos.palette.repository.PaletteMemberRepository;
import br.com.coletivos.palette.repository.PaletteRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaletteServiceTest {

  @Mock
  private PaletteRepository paletteRepository;

  @Mock
  private PaletteMemberRepository paletteMemberRepository;

  @InjectMocks
  private PaletteService paletteService;

  @Test
  @DisplayName("TU33 - Criar paleta com sucesso")
  void deveCriarPaletaComSucesso() {
    // valores mockados de forma aleatória
    UUID paletaGeradaId = UUID.randomUUID();

    PaletteRequestDto dto = new PaletteRequestDto();
    dto.setNome("Identidade Visual 2026");
    dto.setDescricao("Paleta principal utilizada nas peças institucionais");
    dto.setVisibilidadePublico(VisibilidadePublico.AMBOS);

    when(paletteRepository.save(any(Palette.class))).thenAnswer(invocation -> {
      Palette salva = invocation.getArgument(0);
      salva.setId(paletaGeradaId);
      return salva;
    });

    PaletteResponseDto response = paletteService.criar(dto);

    assertNotNull(response);
    assertEquals(paletaGeradaId, response.getId());
    assertEquals("Identidade Visual 2026", response.getNome());
    assertEquals(VisibilidadePublico.AMBOS, response.getVisibilidadePublico());

    verify(paletteRepository, times(1)).save(any(Palette.class));
  }
}