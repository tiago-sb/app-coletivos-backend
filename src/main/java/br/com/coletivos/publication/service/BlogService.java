package br.com.coletivos.publication.service;

import br.com.coletivos.publication.repository.BlogRepository;
import br.com.coletivos.publication.repository.ComentarioRepository;

import jakarta.transaction.Transactional;

import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.publication.dto.BlogResponseDto;
import br.com.coletivos.publication.dto.BlogRequestDto;
import br.com.coletivos.publication.dto.AutorResponseDto;
import br.com.coletivos.publication.dto.AutorDto;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.StatusPublicacao;

import br.com.coletivos.publication.model.Blog;
import br.com.coletivos.publication.model.MembroPublicacao;

@Service 
public class BlogService {
  private final BlogRepository blogRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;
  private final MembroRepository membroRepository;
  private final ComentarioRepository comentarioRepository;

  public BlogService(
      BlogRepository blogRepository,
      ColetivoRepository coletivoRepository,
      EventRepository eventRepository,
      MembroRepository membroRepository,
      ComentarioRepository comentarioRepository) {
    
    this.blogRepository = blogRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
    this.comentarioRepository = comentarioRepository;
  }

  @Transactional 
  public BlogResponseDto criar(BlogRequestDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    var evento = dto.eventoId() != null
      ? eventRepository.findById(dto.eventoId()).orElse(null)
      : null;

    var blog = Blog.builder()
      .coletivo(coletivo)
      .evento(evento)
      .titulo(dto.titulo())
      .conteudo(dto.conteudo())
      .statusPublicacao(dto.statusPublicacao())
      .visibilidadePublico(dto.visibilidadePublico())
      .resumo(dto.resumo())
      .imagemCapaUrl(dto.imagemCapaUrl())
      .categoria(dto.categoria())
      .permitirComentarios(dto.permitirComentarios() != null ? dto.permitirComentarios() : true)
      .build();

    adicionarAutores(blog, dto.autoresIds());

    var blogSalvo = blogRepository.save(blog);
    return fromEntity(blogSalvo, 0L);
  }

  @Transactional
  public BlogResponseDto alterar(UUID id, BlogRequestDto dto) {
    var blog = blogRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Postagem do blog não encontrada com ID: " + id));

    if (!blog.getColetivo().getId().equals(dto.coletivoId())) {
      var novoColetivo = coletivoRepository.findById(dto.coletivoId())
        .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));
      
      blog.setColetivo(novoColetivo);
    }

    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId())
          .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + dto.eventoId()));
      
      blog.setEvento(evento);
    } else {
      blog.setEvento(null);
    }

    blog.setTitulo(dto.titulo());
    blog.setConteudo(dto.conteudo());
    blog.setStatusPublicacao(dto.statusPublicacao());
    blog.setVisibilidadePublico(dto.visibilidadePublico());

    blog.setResumo(dto.resumo());
    blog.setImagemCapaUrl(dto.imagemCapaUrl());
    blog.setCategoria(dto.categoria());
    
    if (dto.permitirComentarios() != null) {
      blog.setPermitirComentarios(dto.permitirComentarios());
    }

    blog.getAutores().clear();
    adicionarAutores(blog, dto.autoresIds());

    var blogAtualizado = blogRepository.save(blog);
    long totalComentarios = comentarioRepository.countByPublicacaoIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO);

    return fromEntity(blogAtualizado, totalComentarios);
  }

  @Transactional
  public BlogResponseDto buscarPorId(UUID id) {
    var blog = blogRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Postagem não encontrada com ID: " + id));

    long totalComentarios = comentarioRepository.countByPublicacaoIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO);
    
    return fromEntity(blog, totalComentarios);
  }

  @Transactional
  public void inativar(UUID id) {
    var blog = blogRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Postagem do blog não encontrada com ID: " + id));

    blog.setStatusPublicacao(StatusPublicacao.NEGADA);
    
    blogRepository.save(blog);
  }
  
  @Transactional
  public void ativar(UUID id) {
    var blog = blogRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Postagem do blog não encontrada com ID: " + id));

    blog.setStatusPublicacao(StatusPublicacao.ACEITA);
    
    blogRepository.save(blog);
  }

  private void adicionarAutores(Blog blog, List<AutorDto> autores) {
    if (autores != null) {
      for (var autorDto : autores) {
        var membro = membroRepository.findById(autorDto.membroId())
          .orElseThrow(() -> new IllegalArgumentException("Membro autor não encontrado com ID: " + autorDto.membroId()));

        var membroPublicacao = MembroPublicacao.builder()
          .id(new MembroPublicacao.MembroPublicacaoId(autorDto.membroId(), blog.getId()))
          .membro(membro)
          .publicacao(blog)
          .funcaoAutor(autorDto.funcaoAutor())
          .build();

        blog.getAutores().add(membroPublicacao);
      }
    }
  }

  public static BlogResponseDto fromEntity(Blog blog, long totalComentarios) {
    var autoresList = blog.getAutores() != null ? blog.getAutores().stream()
        .map(mp -> new AutorResponseDto(
          mp.getMembro().getMembroId(),
          mp.getMembro().getNome(),
          mp.getFuncaoAutor()
        ))
        .toList() : List.<AutorResponseDto>of();

    return new BlogResponseDto(
      blog.getId(),
      blog.getColetivo() != null ? blog.getColetivo().getId() : null,
      blog.getColetivo() != null ? blog.getColetivo().getNome() : null,
      blog.getEvento() != null ? blog.getEvento().getId() : null,
      blog.getTitulo(),
      blog.getConteudo(),
      autoresList,
      blog.getStatusPublicacao(),
      blog.getVisibilidadePublico(),
      blog.getResumo(),
      blog.getImagemCapaUrl(),
      blog.getCategoria(),
      blog.getPermitirComentarios(),
      totalComentarios
    );
  }
}