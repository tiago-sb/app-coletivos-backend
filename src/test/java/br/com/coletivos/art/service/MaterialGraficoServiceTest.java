package br.com.coletivos.art.service;

import br.com.coletivos.art.dto.MaterialGraficoRequestDTO;
import br.com.coletivos.art.dto.MaterialGraficoResponseDTO;
import br.com.coletivos.art.model.MaterialGrafico;
import br.com.coletivos.art.repository.MaterialGraficoRepository;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.model.Blog;
import br.com.coletivos.publication.repository.PublicacaoRepository;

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
import static org.junit.jupiter.api.Assertions.assertNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MaterialGraficoServiceTest {

  @Mock
  private MaterialGraficoRepository materialGraficoRepository;

  @Mock
  private ColetivoRepository coletivoRepository;

  @Mock
  private EventRepository eventRepository;

  @Mock
  private PublicacaoRepository publicacaoRepository;

  @Mock
  private MembroRepository membroRepository;

  @InjectMocks
  private MaterialGraficoService materialGraficoService;

  @Test
  @DisplayName("TU31 - Criar material gráfico com sucesso")
  void deveCriarMaterialGraficoComSucesso() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID materialGeradoId = UUID.randomUUID();

    MaterialGraficoRequestDTO dto = new MaterialGraficoRequestDTO(
      coletivoId,
      null,
      null,
      null,
      "Banner Adalovelace Week",
      "Arte oficial para divulgação nas redes",
      TipoMaterialGrafico.BANNER,
      "PNG",
      "coletivos.com/banner.png",
      "coletivos.com/banner.fig"
    );

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("AdaLovelace");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(materialGraficoRepository.save(any(MaterialGrafico.class))).thenAnswer(invocation -> {
      MaterialGrafico salvo = invocation.getArgument(0);
      salvo.setId(materialGeradoId);
      return salvo;
    });

    MaterialGraficoResponseDTO response = materialGraficoService.criar(dto);

    assertNotNull(response);
    assertEquals(materialGeradoId, response.id());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals("Banner Adalovelace Week", response.titulo());
    assertEquals(StatusAtivoInativo.ATIVO, response.statusAtivoInativo());
    assertNull(response.publicacaoId());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(publicacaoRepository, never()).findById(any());
    verify(materialGraficoRepository, times(1)).save(any(MaterialGrafico.class));
  }

  @Test
  @DisplayName("TU32 - Criar material gráfico com publicação associada")
  void deveCriarMaterialGraficoAssociadoAUmaPublicacaoComSucesso() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID publicacaoId = UUID.randomUUID();
    UUID materialGeradoId = UUID.randomUUID();

    MaterialGraficoRequestDTO dto = new MaterialGraficoRequestDTO(
      coletivoId,
      null,
      publicacaoId,
      null,
      "Capa para Postagem do Blog",
      "Imagem ilustrando o artigo de abertura",
      TipoMaterialGrafico.BANNER,
      "JPG",
      "coletivos.com/capa-post.jpg",
      null
    );

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("AdaLovelace");

    Blog publicacao = new Blog();
    publicacao.setId(publicacaoId);
    publicacao.setTitulo("Artigo Inaugural");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(publicacaoRepository.findById(publicacaoId)).thenReturn(Optional.of(publicacao));
    when(materialGraficoRepository.save(any(MaterialGrafico.class))).thenAnswer(invocation -> {
        MaterialGrafico salvo = invocation.getArgument(0);
        salvo.setId(materialGeradoId);
        return salvo;
    });

    MaterialGraficoResponseDTO response = materialGraficoService.criar(dto);

    assertNotNull(response);
    assertEquals(materialGeradoId, response.id());
    assertEquals(publicacaoId, response.publicacaoId());
    assertEquals("Artigo Inaugural", response.publicacaoTitulo());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(publicacaoRepository, times(1)).findById(publicacaoId);
    verify(materialGraficoRepository, times(1)).save(any(MaterialGrafico.class));
  }
}