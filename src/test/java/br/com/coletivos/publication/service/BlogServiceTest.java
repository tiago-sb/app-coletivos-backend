package br.com.coletivos.publication.service;

import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.CategoriaPublicacao;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.event.model.Academico;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.dto.AutorDto;
import br.com.coletivos.publication.dto.BlogRequestDto;
import br.com.coletivos.publication.dto.BlogResponseDto;
import br.com.coletivos.publication.model.Blog;
import br.com.coletivos.publication.repository.BlogRepository;
import br.com.coletivos.publication.repository.ComentarioRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BlogServiceTest {

  @Mock
  private BlogRepository blogRepository;

  @Mock
  private ColetivoRepository coletivoRepository;

  @Mock
  private EventRepository eventRepository;

  @Mock
  private MembroRepository membroRepository;

  @Mock
  private ComentarioRepository comentarioRepository;

  @InjectMocks
  private BlogService blogService;

  @Test
  @DisplayName("TU28 - Criar postagem para blog com sucesso")
  void deveCriarPostagemParaBlogComSucesso() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID eventoId = UUID.randomUUID();
    UUID autorId = UUID.randomUUID();
    UUID blogGeradoId = UUID.randomUUID();

    AutorDto autorDto = new AutorDto(autorId, "AUTOR_PRINCIPAL_POSTAGEM");

    BlogRequestDto dto = new BlogRequestDto(
      coletivoId,
      eventoId,
      "Lançamento da Plataforma Coletivos",
      "Conteúdo completo da postagem no blog acadêmico",
      List.of(autorDto),
      StatusPublicacao.ACEITA,
      VisibilidadePublico.EXTERNO,
      "Resumo da postagem...",
      "coletivos.com/capa.png",
      15,
      CategoriaPublicacao.NOTICIAS,
      true
    );

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("AdaLovelace");

    Academico evento = new Academico();
    evento.setId(eventoId);

    Membro autor = new Membro();
    autor.setMembroId(autorId);
    autor.setNome("Usuário Teste");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(eventRepository.findById(eventoId)).thenReturn(Optional.of(evento));
    when(membroRepository.findById(autorId)).thenReturn(Optional.of(autor));

    when(blogRepository.save(any(Blog.class))).thenAnswer(invocation -> {
      Blog salvo = invocation.getArgument(0);
      salvo.setId(blogGeradoId);
      return salvo;
    });

    BlogResponseDto response = blogService.criar(dto);

    assertNotNull(response);
    assertEquals(blogGeradoId, response.id());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals(eventoId, response.eventoId());
    assertEquals("Lançamento da Plataforma Coletivos", response.titulo());
    assertEquals(1, response.autores().size());
    assertEquals("Usuário Teste", response.autores().get(0).nome());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(eventRepository, times(1)).findById(eventoId);
    verify(blogRepository, times(1)).save(any(Blog.class));
  }

  @Test
  @DisplayName("TU29 - Criar postagem de blog sem coletivo associado")
  void deveImpedirCriacaoDePostagemQuandoColetivoNaoExiste() {
    UUID coletivoInexistenteId = UUID.randomUUID();

    BlogRequestDto dto = new BlogRequestDto(
      coletivoInexistenteId,
      null,
      "Lançamento da Plataforma Coletivos",
      "Conteúdo completo da postagem no blog acadêmico",
      List.of(),
      StatusPublicacao.ACEITA,
      VisibilidadePublico.EXTERNO,
      "Resumo da postagem...",
      "coletivos.com/capa.png",
      15,
      CategoriaPublicacao.NOTICIAS,
      true
    );

    when(coletivoRepository.findById(coletivoInexistenteId)).thenReturn(Optional.empty());

    IllegalArgumentException exception = assertThrows(
      IllegalArgumentException.class,
      () -> blogService.criar(dto)
    );

    assertEquals("Coletivo não encontrado com ID: " + coletivoInexistenteId, exception.getMessage());

    verify(coletivoRepository, times(1)).findById(coletivoInexistenteId);
    verify(eventRepository, never()).findById(any());
    verify(blogRepository, never()).save(any());
  }

  @Test
  @DisplayName("TU30 - Alterar blog com sucesso")
  void deveAlterarPostagemDoBlogComSucesso() {
    // valores mockados de forma aleatória
    UUID blogId = UUID.randomUUID();
    UUID coletivoId = UUID.randomUUID();

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);
    coletivo.setNome("Coletivo de Computação");

    Blog blogExistente = Blog.builder()
      .id(blogId)
      .coletivo(coletivo)
      .titulo("Título Antigo")
      .conteudo("Conteúdo Antigo")
      .statusPublicacao(StatusPublicacao.ACEITA)
      .visibilidadePublico(VisibilidadePublico.EXTERNO)
      .autores(new ArrayList<>())
      .build();

    BlogRequestDto dtoAtualizado = new BlogRequestDto(
      coletivoId,
      null,
      "Título Atualizado",
      "Conteúdo Atualizado com Novos Detalhes",
      List.of(),
      StatusPublicacao.ACEITA,
      VisibilidadePublico.AMBOS,
      "Novo Resumo",
      "https://storage.coletivos.com/nova-capa.png",
      10,
      CategoriaPublicacao.NOTICIAS,
      false
    );

    when(blogRepository.findById(blogId)).thenReturn(Optional.of(blogExistente));
    when(blogRepository.save(any(Blog.class))).thenAnswer(invocation -> invocation.getArgument(0));
    when(comentarioRepository.countByPublicacaoIdAndStatusAtivoInativo(blogId, StatusAtivoInativo.ATIVO))
      .thenReturn(5L);

    BlogResponseDto response = blogService.alterar(blogId, dtoAtualizado);

    assertNotNull(response);
    assertEquals(blogId, response.id());
    assertEquals("Título Atualizado", response.titulo());
    assertEquals("Conteúdo Atualizado com Novos Detalhes", response.conteudo());
    assertEquals(StatusPublicacao.ACEITA, response.statusPublicacao());
    assertEquals(VisibilidadePublico.AMBOS, response.visibilidadePublico());
    assertFalse(response.permitirComentarios());
    assertEquals(5L, response.totalComentarios());

    verify(blogRepository, times(1)).findById(blogId);
    verify(blogRepository, times(1)).save(blogExistente);
  }
}