package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.dto.AtualizarDebateDto;
import br.com.coletivos.event.dto.CriarDebateDto;
import br.com.coletivos.event.model.Debate;
import br.com.coletivos.event.model.Debatente;
import br.com.coletivos.event.repository.DebateRepository;
import br.com.coletivos.member.repository.MembroRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class DebateService {
  private final DebateRepository debateRepository;
  private final MembroRepository membroRepository;
  
  public DebateService(DebateRepository debateRepository, MembroRepository membroRepository) {
    this.debateRepository = debateRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public Debate criar(CriarDebateDto dto) {
    var debate = Debate.builder()
      .nome(dto.getNome())
      .descricao(dto.getDescricao())
      .localizacao(dto.getLocalizacao())
      .dataInicio(dto.getDataInicio())
      .dataFim(dto.getDataFim())
      .horaInicio(dto.getHoraInicio())
      .horaFim(dto.getHoraFim())
      .linkExterno(dto.getLinkExterno())
      .quantidadeInscricoes(dto.getQuantidadeInscricoes())
      .visibilidadePublico(dto.getVisibilidadePublico())
      .statusExecucao(dto.getStatusExecucao())
      .build();

    if (dto.getDebatentes() != null) {
      var listaDebatentes = dto.getDebatentes().stream().map(dDto -> {
          var debatenteBuilder = Debatente.builder()
            .debate(debate)
            .nomeDebatenteExterno(dDto.nomeDebatenteExterno());

          if (dDto.membroId() != null) {
            var membro = membroRepository.findById(dDto.membroId())
                    .orElseThrow(() -> new EntityNotFoundException("Membro debatente não encontrado com ID: " + dDto.membroId()));
            debatenteBuilder.membro(membro);
          }

          return debatenteBuilder.build();
      }).toList();
      debate.setDebatentes(listaDebatentes);
    }

    return debateRepository.save(debate);
  }

    @Transactional
    public Debate atualizar(UUID id, AtualizarDebateDto dto) {
      var debate = debateRepository.findById(id)
              .orElseThrow(() -> new EntityNotFoundException("Debate não encontrado com ID: " + id));

      debate.setNome(dto.nome());
      debate.setDescricao(dto.descricao());
      debate.setLocalizacao(dto.localizacao());
      debate.setDataInicio(dto.dataInicio());
      debate.setDataFim(dto.dataFim());
      debate.setHoraInicio(dto.horaInicio());
      debate.setHoraFim(dto.horaFim());
      debate.setLinkExterno(dto.linkExterno());
      debate.setQuantidadeInscricoes(dto.quantidadeInscricoes());
      debate.setVisibilidadePublico(dto.visibilidadePublico());
      debate.setStatusExecucao(dto.statusExecucao());

      if (debate.getDebatentes() != null) {
        debate.getDebatentes().clear();
      }

      if (dto.debatentes() != null) {
        var novosDebatentes = dto.debatentes().stream().map(dDto -> {
          var debatenteBuilder = Debatente.builder()
            .debate(debate)
            .nomeDebatenteExterno(dDto.nomeDebatenteExterno());

          if (dDto.membroId() != null) {
            var membro = membroRepository.findById(dDto.membroId())
                    .orElseThrow(() -> new EntityNotFoundException("Membro debatente não encontrado com ID: " + dDto.membroId()));
            debatenteBuilder.membro(membro);
          }

          return debatenteBuilder.build();
        }).toList();
        debate.getDebatentes().addAll(novosDebatentes);
      }

      return debateRepository.save(debate);
    }
}
