package br.com.coletivos.complaint.service;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.complaint.dto.DenunciaRequestDto;
import br.com.coletivos.complaint.dto.DenunciaResponseDto;
import br.com.coletivos.complaint.model.Denuncia;
import br.com.coletivos.complaint.model.DenunciaImagem;
import br.com.coletivos.complaint.repository.DenunciaImagemRepository;
import br.com.coletivos.complaint.repository.DenunciaRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DenunciaServiceTest {

  @Mock
  private DenunciaRepository denunciaRepository;

  @Mock
  private DenunciaImagemRepository denunciaImagemRepository;

  @InjectMocks
  private DenunciaService denunciaService;

  @Test
  @DisplayName("TU25 - Criar denúncia com sucesso")
  void deveCriarDenunciaSemImagensQuandoUrlImagesForNulo() {
    // valores mockados de forma aleatória
    UUID denunciaGeradaId = UUID.randomUUID();
    DenunciaRequestDto dto = new DenunciaRequestDto(
      "Denúncia Anônima",
      "Denúncia anônima sem anexos",
      null
    );

    when(denunciaRepository.save(any(Denuncia.class))).thenAnswer(invocation -> {
      Denuncia salva = invocation.getArgument(0);
      salva.setId(denunciaGeradaId);
      return salva;
    });

    DenunciaResponseDto response = denunciaService.criar(dto);

    assertNotNull(response);
    assertEquals(denunciaGeradaId, response.id());
    assertEquals("Denúncia Anônima", response.titulo());
    assertEquals(StatusAtivoInativo.ATIVO, response.statusAtivoInativo());
    assertNotNull(response.imagens());
    assertTrue(response.imagens().isEmpty());

    verify(denunciaRepository, times(1)).save(any(Denuncia.class));
    verify(denunciaImagemRepository, never()).saveAll(anyList());
  }

  @Test
  @DisplayName("TU26 - Criar denúncia com imagens")
  void deveCriarDenunciaAcompanhadaDeImagensComSucesso() {
    // valores mockados de forma aleatória
    UUID denunciaGeradaId = UUID.randomUUID();
    UUID img1Id = UUID.randomUUID();
    UUID img2Id = UUID.randomUUID();

    List<String> urlsImages = List.of(
      "coletivos.com/denuncia-1.png",
      "coletivos.com/denuncia-2.png"
    );

    DenunciaRequestDto dto = new DenunciaRequestDto(
      "Denúncia Anônima",
      "Denúncia anônima com imagens em anexo",
      urlsImages
    );

    when(denunciaRepository.save(any(Denuncia.class))).thenAnswer(invocation -> {
      Denuncia salva = invocation.getArgument(0);
      salva.setId(denunciaGeradaId);
      return salva;
    });

    when(denunciaImagemRepository.saveAll(anyList())).thenAnswer(invocation -> {
      List<DenunciaImagem> lista = invocation.getArgument(0);
      lista.get(0).setId(img1Id);
      lista.get(1).setId(img2Id);
      return lista;
    });

    DenunciaResponseDto response = denunciaService.criar(dto);

    assertNotNull(response);
    assertEquals(denunciaGeradaId, response.id());
    assertEquals(2, response.imagens().size());
    assertEquals(img1Id, response.imagens().get(0).id());
    assertEquals("coletivos.com/denuncia-1.png", response.imagens().get(0).urlImagem());

    verify(denunciaRepository, times(1)).save(any(Denuncia.class));
    verify(denunciaImagemRepository, times(1)).saveAll(anyList());
  }

  @Test
  @DisplayName("TU27 - Criar denúncia com lista de imagens vazia")
  void deveCriarDenunciaQuandoListaDeImagensEstiverVazia() {
    // valores mockados de forma aleatória
    UUID denunciaGeradaId = UUID.randomUUID();
    DenunciaRequestDto dto = new DenunciaRequestDto(
      "Denúncia Anônima",
      "Denúncia anônima sem anexos",
      List.of()
    );

    when(denunciaRepository.save(any(Denuncia.class))).thenAnswer(invocation -> {
      Denuncia salva = invocation.getArgument(0);
      salva.setId(denunciaGeradaId);
      return salva;
    });

    DenunciaResponseDto response = denunciaService.criar(dto);

    assertNotNull(response);
    assertEquals(denunciaGeradaId, response.id());
    assertTrue(response.imagens().isEmpty());

    verify(denunciaRepository, times(1)).save(any(Denuncia.class));
    verify(denunciaImagemRepository, never()).saveAll(anyList());
  }
}