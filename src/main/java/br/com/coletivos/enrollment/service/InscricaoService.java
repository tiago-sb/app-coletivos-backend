package br.com.coletivos.enrollment.service;

import br.com.coletivos.enrollment.dto.InscricaoExternoRequestDTO;
import br.com.coletivos.enrollment.dto.InscricaoMembroRequestDTO;
import br.com.coletivos.enrollment.dto.InscricaoResponseDTO;
import br.com.coletivos.enrollment.model.Inscricao;
import br.com.coletivos.enrollment.model.Inscreve;
import br.com.coletivos.enrollment.repository.InscricaoRepository;
import br.com.coletivos.enrollment.repository.InscreveRepository;
import br.com.coletivos.event.model.Event;
import br.com.coletivos.event.repository.EventRepository; // Assumindo o repositório existente de Event
import br.com.coletivos.member.repository.MembroRepository; // Assumindo o repositório existente de Membro

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class InscricaoService {

  private final InscricaoRepository inscricaoRepository;
  private final InscreveRepository inscreveRepository;
  private final EventRepository eventRepository;
  private final MembroRepository membroRepository;

  public InscricaoService(
      InscricaoRepository inscricaoRepository,
      InscreveRepository inscreveRepository,
      EventRepository eventRepository,
      MembroRepository membroRepository) {
    
    this.inscricaoRepository = inscricaoRepository;
    this.inscreveRepository = inscreveRepository;
    this.eventRepository = eventRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public InscricaoResponseDTO inscreverMembro(UUID membroId, InscricaoMembroRequestDTO dto) {
    var evento = buscarEventoOuLancarExcecao(dto.eventoId());

    validarLimiteInscricoes(dto.eventoId());

    if (inscricaoRepository.existsByEventoIdAndMembroMembroId(dto.eventoId(), membroId)) {
      throw new IllegalArgumentException("Membro já está inscrito neste evento.");
    }

    validarConflitoHorarioMembro(membroId, evento);

    var membro = membroRepository.findById(membroId)
      .orElseThrow(() -> new IllegalArgumentException("Membro não encontrado com ID: " + membroId));

    var inscricao = new Inscricao();
    inscricao.setEvento(evento);
    inscricao.setMembro(membro);
    inscricao.setDataInscricao(LocalDateTime.now());

    var salva = inscricaoRepository.save(inscricao);
    
    return fromEntity(salva);
  }

  @Transactional
  public InscricaoResponseDTO inscreverExterno(InscricaoExternoRequestDTO dto) {
    var evento = buscarEventoOuLancarExcecao(dto.eventoId());

    validarLimiteInscricoes(dto.eventoId());

    if (inscricaoRepository.existsByEventoIdAndInscreveCpf(dto.eventoId(), dto.cpf())) {
      throw new IllegalArgumentException("Este CPF já está inscrito neste evento.");
    }

    validarConflitoHorarioExterno(dto.cpf(), evento);

    var inscreve = inscreveRepository.findByCpf(dto.cpf())
        .orElseGet(() -> {
          var novo = new Inscreve();
          novo.setInscreveId(UUID.randomUUID());
          novo.setNome(dto.nome());
          novo.setCpf(dto.cpf());
          novo.setMatricula(dto.matricula());
          
          return inscreveRepository.save(novo);
        });

    var inscricao = new Inscricao();
    inscricao.setEvento(evento);
    inscricao.setInscreve(inscreve);
    inscricao.setDataInscricao(LocalDateTime.now());

    var salva = inscricaoRepository.save(inscricao);
    
    return fromEntity(salva);
  }

  @Transactional
  public void cancelarInscricao(UUID inscricaoId) {
    var inscricao = inscricaoRepository.findById(inscricaoId)
      .orElseThrow(() -> new IllegalArgumentException("Inscrição não encontrada com ID: " + inscricaoId));

    inscricaoRepository.delete(inscricao);
  }

  @Transactional(readOnly = true)
  public List<InscricaoResponseDTO> listarPorEvento(UUID eventoId) {
    buscarEventoOuLancarExcecao(eventoId);

    return inscricaoRepository.findByEventoId(eventoId).stream()
      .map(InscricaoService::fromEntity)
      .toList();
  }

  @Transactional(readOnly = true)
  public long contarInscricoesPorEvento(UUID eventoId) {
    buscarEventoOuLancarExcecao(eventoId);
    
    return inscricaoRepository.countByEventoId(eventoId);
  }

  @Transactional(readOnly = true)
  public boolean atingiuLimiteInscricoes(UUID eventoId) {
    var evento = buscarEventoOuLancarExcecao(eventoId);

    if (evento.getQuantidadeInscricoes() == null) {
      return false;
    }

    long totalInscritos = inscricaoRepository.countByEventoId(eventoId);
    
    return totalInscritos >= evento.getQuantidadeInscricoes();
  }

  private void validarConflitoHorarioMembro(UUID membroId, Event novoEvento) {
    if (novoEvento.getDataInicio() != null && novoEvento.getDataFim() != null
        && novoEvento.getHoraInicio() != null && novoEvento.getHoraFim() != null) {

      boolean conflito = inscricaoRepository.existeConflitoHorarioMembro(
        membroId,
        novoEvento.getId(),
        novoEvento.getDataInicio(),
        novoEvento.getDataFim(),
        novoEvento.getHoraInicio(),
        novoEvento.getHoraFim()
      );

      if (conflito) {
        throw new IllegalStateException("Conflito de horário: Você já possui uma inscrição confirmada em outro evento que coincide com este horário.");
      }
    }
  }

  private void validarConflitoHorarioExterno(String cpf, Event novoEvento) {
    if (novoEvento.getDataInicio() != null && novoEvento.getDataFim() != null
        && novoEvento.getHoraInicio() != null && novoEvento.getHoraFim() != null) {

      boolean conflito = inscricaoRepository.existeConflitoHorarioExterno(
        cpf,
        novoEvento.getId(),
        novoEvento.getDataInicio(),
        novoEvento.getDataFim(),
        novoEvento.getHoraInicio(),
        novoEvento.getHoraFim()
      );

      if (conflito) {
        throw new IllegalStateException("Conflito de horário: Este CPF já possui uma inscrição confirmada em outro evento que coincide com este horário.");
      }
    }
  }

  private void validarLimiteInscricoes(UUID eventoId) {
    if (atingiuLimiteInscricoes(eventoId)) {
      throw new IllegalStateException("O evento já atingiu o limite máximo de inscrições.");
    }
  }

  private Event buscarEventoOuLancarExcecao(UUID eventoId) {
    return eventRepository.findById(eventoId)
      .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + eventoId));
  }

  public static InscricaoResponseDTO fromEntity(Inscricao inscricao) {
    boolean ehMembro = inscricao.getMembro() != null;

    return new InscricaoResponseDTO(
      inscricao.getInscricaoId(),
      inscricao.getEvento().getId(),
      inscricao.getEvento().getNome(),
      ehMembro ? "MEMBRO" : "EXTERNO",
      ehMembro ? inscricao.getMembro().getMembroId() : null,
      !ehMembro && inscricao.getInscreve() != null ? inscricao.getInscreve().getInscreveId() : null,
      ehMembro ? inscricao.getMembro().getNome() : (inscricao.getInscreve() != null ? inscricao.getInscreve().getNome() : null),
      ehMembro ? inscricao.getMembro().getCpf() : (inscricao.getInscreve() != null ? inscricao.getInscreve().getCpf() : null),
      inscricao.getDataInscricao()
    );
  }
}