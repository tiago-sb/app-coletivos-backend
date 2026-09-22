package br.com.coletivos.publication.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import br.com.coletivos.publication.repository.AtaRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.model.Ata;
import br.com.coletivos.publication.model.MembroPublicacao;
import br.com.coletivos.publication.dto.CriarAtaDto;
import br.com.coletivos.publication.dto.AtualizarAtaDto;

@Service 
public class AtaService {
  private final AtaRepository ataRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;  
  private final MembroRepository membroRepository;

  public AtaService(
    AtaRepository ataRepository, ColetivoRepository coletivoRepository, 
    EventRepository eventRepository, MembroRepository membroRepository) {
    this.ataRepository = ataRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional 
  public Ata criar(CriarAtaDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new EntityNotFoundException("Coletivo não encontrado com ID: " + dto.coletivoId()));
    
    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    var ata = Ata.builder()
      .titulo(dto.titulo())
      .conteudo(dto.conteudo())
      .coletivo(coletivo)
      .evento(evento)
      .statusPublicacao(dto.statusPublicacao())
      .visibilidadePublico(dto.visibilidadePublico())
      .data(dto.data())
      .horaInicio(dto.horaInicio())
      .horaFim(dto.horaFim())
      .build();

    if (dto.autores() != null) {
      List<MembroPublicacao> autores = dto.autores()
        .stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(ata)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      ata.setAutores(autores);
    }
    return ataRepository.save(ata);
  }

  @Transactional
  public Ata atualizar(UUID id, AtualizarAtaDto dto) {
    var ata = ataRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Ata não encontrada com ID: " + id));
    
    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    ata.setTitulo(dto.titulo());
    ata.setConteudo(dto.conteudo());
    ata.setEvento(evento);
    ata.setStatusPublicacao(dto.statusPublicacao());
    ata.setVisibilidadePublico(dto.visibilidadePublico());
    ata.setData(dto.data());
    ata.setHoraInicio(dto.horaInicio());
    ata.setHoraFim(dto.horaFim());

    if (dto.autores() != null) {
      ata.getAutores().clear();

      var novosAutores = dto.autores().stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(ata)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      ata.getAutores().addAll(novosAutores);
    }
    
    return ataRepository.save(ata);
  }
}