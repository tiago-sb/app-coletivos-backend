package br.com.coletivos.publication.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import br.com.coletivos.publication.model.ArtigoOrientador;
import br.com.coletivos.publication.model.MembroPublicacao;
import br.com.coletivos.publication.model.Artigo;
import br.com.coletivos.publication.dto.CriarArtigoDto;
import br.com.coletivos.publication.dto.AtualizarArtigoDto;
import br.com.coletivos.publication.repository.ArtigoRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.event.repository.EventRepository;

@Service 
public class ArtigoService {
  private final ArtigoRepository artigoRepository;
  private final MembroRepository membroRepository; 
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;

  public ArtigoService(
    ArtigoRepository artigoRepository, ColetivoRepository coletivoRepository, 
    EventRepository eventRepository, MembroRepository membroRepository) {
    this.artigoRepository = artigoRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional 
  public Artigo criar(CriarArtigoDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new EntityNotFoundException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    var artigo = Artigo.builder()
      .titulo(dto.titulo())
      .conteudo(dto.conteudo())
      .coletivo(coletivo)
      .evento(evento)
      .statusPublicacao(dto.statusPublicacao())
      .visibilidadePublico(dto.visibilidadePublico())
      .resumo(dto.resumo())
      .build();

    if (dto.orientadores() != null) {
      List<ArtigoOrientador> orientadores = dto.orientadores()
        .stream()
        .map(orientadorDto  -> ArtigoOrientador.builder()
          .nomeOrientador(orientadorDto.nomeOrientador())
          .artigo(artigo)
          .build()
        )
        .collect(Collectors.toList());

      artigo.setOrientadores(orientadores);
    }

    if (dto.autores() != null) {
      List<MembroPublicacao> autores = dto.autores()
            .stream()
            .map(autorDto -> {
                // Busca o membro no banco pelo ID enviado no DTO
                var membro = membroRepository.findById(autorDto.membroId())
                    .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

                return MembroPublicacao.builder()
                    .membro(membro)
                    .publicacao(artigo) // Ou a variável da publicação correspondente (ata, foto, etc.)
                    .funcaoAutor(autorDto.funcaoAutor())
                    .build();
            })
            .collect(Collectors.toList());

        artigo.setAutores(autores);
    }

    return artigoRepository.save(artigo);
  }

  @Transactional
  public Artigo atualizar(UUID id, AtualizarArtigoDto dto) {
    var artigo = artigoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Artigo não encontrado com ID: " + id));

    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    artigo.setTitulo(dto.titulo());
    artigo.setConteudo(dto.conteudo());
    artigo.setEvento(evento);
    artigo.setStatusPublicacao(dto.statusPublicacao());
    artigo.setVisibilidadePublico(dto.visibilidadePublico());
    artigo.setResumo(dto.resumo());

    if (dto.orientadores() != null) {
      artigo.getOrientadores().clear();
      
      var novosOrientadores = dto.orientadores().stream()
        .map(orientadorDto -> ArtigoOrientador.builder()
          .nomeOrientador(orientadorDto.nomeOrientador())
          .artigo(artigo)
          .build()
        )
        .toList();
      
      artigo.getOrientadores().addAll(novosOrientadores);
    }

    if (dto.autores() != null) {
      artigo.getAutores().clear();

      var novosAutores = dto.autores().stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(artigo)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      artigo.getAutores().addAll(novosAutores);
    }

    return artigoRepository.save(artigo);
  }
}
