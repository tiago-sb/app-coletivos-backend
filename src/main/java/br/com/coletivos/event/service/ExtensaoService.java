package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.repository.ExtensaoRepository;
import br.com.coletivos.group.repository.GrupoRepository;
import br.com.coletivos.paper.repository.PaperRepository;

import br.com.coletivos.event.model.EventoExtensao;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import br.com.coletivos.event.dto.CriarEventoExtensaoDTO;
import br.com.coletivos.event.dto.AtualizarEventoExtensaoDTO;

@Service 
public class ExtensaoService {

  private final ExtensaoRepository extensaoRepository;
  private final GrupoRepository grupoRepository;
  private final PaperRepository paperRepository;

  public ExtensaoService(ExtensaoRepository extensaoRepository, 
    GrupoRepository grupoRepository, PaperRepository paperRepository) {
    
    this.extensaoRepository = extensaoRepository;
    this.grupoRepository = grupoRepository;
    this.paperRepository = paperRepository;
  }

  @Transactional 
  public EventoExtensao criar(CriarEventoExtensaoDTO dto) {
    var extensao = EventoExtensao.builder()
      .nome(dto.nome())
      .descricao(dto.descricao())
      .localizacao(dto.localizacao())
      .dataInicio(dto.dataInicio())
      .dataFim(dto.dataFim())
      .horaInicio(dto.horaInicio())
      .horaFim(dto.horaFim())
      .linkExterno(dto.linkExterno())
      .quantidadeInscricoes(dto.quantidadeInscricoes())
      .visibilidadePublico(dto.visibilidadePublico())
      .statusExecucao(dto.statusExecucao())    
      .cargaHoraria(dto.cargaHoraria())
      .unidadeProponente(dto.unidadeProponente())
      .build();

    if (dto.grupoOrigemId() != null) {
      extensao.setGrupoOrigem(grupoRepository.getReferenceById(dto.grupoOrigemId()));
    }

    if (dto.papelOrigemId() != null) {
      extensao.setPapelOrigem(paperRepository.getReferenceById(dto.papelOrigemId()));
    }

    if (dto.grupoAlvoId() != null) {
      extensao.setGrupoAlvo(grupoRepository.getReferenceById(dto.grupoAlvoId()));
    }

    if (dto.papelAlvoId() != null) {
      extensao.setPapelAlvo(paperRepository.getReferenceById(dto.papelAlvoId()));
    }
    
    return extensaoRepository.save(extensao);
  }

  @Transactional
  public EventoExtensao atualizar(UUID id, AtualizarEventoExtensaoDTO dto) {
    var extensao = extensaoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Evento de extensão não encontrado com ID: " + id));

    extensao.setNome(dto.nome());
    extensao.setDescricao(dto.descricao());
    extensao.setLocalizacao(dto.localizacao());
    extensao.setDataInicio(dto.dataInicio());
    extensao.setDataFim(dto.dataFim());
    extensao.setHoraInicio(dto.horaInicio());
    extensao.setHoraFim(dto.horaFim());
    extensao.setLinkExterno(dto.linkExterno());
    extensao.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    extensao.setVisibilidadePublico(dto.visibilidadePublico());
    extensao.setStatusExecucao(dto.statusExecucao());
    extensao.setCargaHoraria(dto.cargaHoraria());
    extensao.setUnidadeProponente(dto.unidadeProponente());
    extensao.setGrupoOrigem(dto.grupoOrigemId() != null ? grupoRepository.getReferenceById(dto.grupoOrigemId()) : null);
    extensao.setPapelOrigem(dto.papelOrigemId() != null ? paperRepository.getReferenceById(dto.papelOrigemId()) : null);
    extensao.setGrupoAlvo(dto.grupoAlvoId() != null ? grupoRepository.getReferenceById(dto.grupoAlvoId()) : null);
    extensao.setPapelAlvo(dto.papelAlvoId() != null ? paperRepository.getReferenceById(dto.papelAlvoId()) : null);

    return extensaoRepository.save(extensao);
  }
}