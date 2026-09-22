package br.com.coletivos.publication.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.publication.dto.AtualizarRelatorioDto;
import br.com.coletivos.publication.dto.CriarRelatorioDto;
import br.com.coletivos.publication.model.Relatorio;
import br.com.coletivos.publication.repository.RelatorioRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.model.MembroPublicacao;

@Service 
public class RelatorioService {
  private final RelatorioRepository relatorioRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;
  private final MembroRepository membroRepository;

  public RelatorioService(
    RelatorioRepository relatorioRepository, ColetivoRepository coletivoRepository, 
    EventRepository eventRepository, MembroRepository membroRepository) {
    this.relatorioRepository = relatorioRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public Relatorio criar(CriarRelatorioDto dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new EntityNotFoundException("Coletivo não encontrado com ID: " + dto.coletivoId()));
    
    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    var relatorio = Relatorio.builder()
      .titulo(dto.titulo())
      .conteudo(dto.conteudo())
      .coletivo(coletivo)
      .evento(evento)
      .statusPublicacao(dto.statusPublicacao())
      .visibilidadePublico(dto.visibilidadePublico())
      .descricao(dto.descricao())
      .build();

    if (dto.autores() != null) {
      List<MembroPublicacao> autores = dto.autores()
        .stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(relatorio)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      relatorio.setAutores(autores);
    }

    return relatorioRepository.save(relatorio);
  }

  @Transactional
  public Relatorio atualizar(UUID id, AtualizarRelatorioDto dto) {
    var relatorio = relatorioRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Relatório não encontrado com ID: " + id));
    
    var evento = dto.eventoId() != null ? eventRepository.findById(dto.eventoId()).orElse(null) : null;

    relatorio.setTitulo(dto.titulo());
    relatorio.setConteudo(dto.conteudo());
    relatorio.setEvento(evento);
    relatorio.setStatusPublicacao(dto.statusPublicacao());
    relatorio.setVisibilidadePublico(dto.visibilidadePublico());
    relatorio.setDescricao(dto.descricao());

    if (dto.autores() != null) {
      relatorio.getAutores().clear();

      var novosAutores = dto.autores().stream()
        .map(autorDto -> {
          var membro = membroRepository.findById(autorDto.membroId())
            .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + autorDto.membroId()));

          return MembroPublicacao.builder()
            .membro(membro)
            .publicacao(relatorio)
            .funcaoAutor(autorDto.funcaoAutor())
            .build();
        })
        .toList();

      relatorio.getAutores().addAll(novosAutores);
    }
    
    return relatorioRepository.save(relatorio);
  }
}
