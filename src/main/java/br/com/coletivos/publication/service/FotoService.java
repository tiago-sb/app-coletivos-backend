package br.com.coletivos.publication.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import br.com.coletivos.publication.repository.FotoRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.publication.model.Foto;
import br.com.coletivos.publication.dto.CriarFotoDto;
import br.com.coletivos.publication.dto.AtualizarFotoDto;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.model.MembroPublicacao;

@Service 
public class FotoService {
  private final FotoRepository fotoRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;
  private final MembroRepository membroRepository;

  public FotoService(
    FotoRepository fotoRepository, ColetivoRepository coletivoRepository, 
    EventRepository eventRepository, MembroRepository membroRepository) {
    this.fotoRepository = fotoRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional 
  public Foto criar(CriarFotoDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new EntityNotFoundException("Coletivo não encontrado com ID: " + dto.coletivoId()));
    
    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    var foto = Foto.builder()
      .titulo(dto.titulo())
      .conteudo(dto.conteudo())
      .coletivo(coletivo)
      .evento(evento)
      .statusPublicacao(dto.statusPublicacao())
      .visibilidadePublico(dto.visibilidadePublico())
      .legenda(dto.legenda())
      .curtidas(dto.curtidas() != null ? dto.curtidas() : 0)
      .localizacao(dto.localizacao())
      .build();
    
      if (dto.autores() != null) {
        List<MembroPublicacao> autores = dto.autores()
        .stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(foto)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      foto.setAutores(autores);
    }

    return fotoRepository.save(foto);
  }

  @Transactional
  public Foto atualizar(UUID id, AtualizarFotoDto dto) {
    var foto = fotoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Foto não encontrada com ID: " + id));
    
    if (dto.titulo() != null) foto.setTitulo(dto.titulo());
    if (dto.conteudo() != null) foto.setConteudo(dto.conteudo());
    if (dto.statusPublicacao() != null) foto.setStatusPublicacao(dto.statusPublicacao());
    if (dto.visibilidadePublico() != null) foto.setVisibilidadePublico(dto.visibilidadePublico());
    if (dto.legenda() != null) foto.setLegenda(dto.legenda());
    if (dto.curtidas() != null) foto.setCurtidas(dto.curtidas());
    if (dto.localizacao() != null) foto.setLocalizacao(dto.localizacao());
    
    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId()).orElse(null);
      foto.setEvento(evento);
    }

    if (dto.autores() != null) {
      foto.getAutores().clear();

      var novosAutores = dto.autores().stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(foto)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      foto.getAutores().addAll(novosAutores);
    }
    
    return fotoRepository.save(foto);
  }
}
