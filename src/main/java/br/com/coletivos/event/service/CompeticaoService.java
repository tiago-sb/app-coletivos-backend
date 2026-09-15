package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.dto.AtualizarCompeticaoDto;
import br.com.coletivos.event.dto.CriarCompeticaoDto;
import br.com.coletivos.event.model.Competicao;
import br.com.coletivos.event.model.ItemRanking;
import br.com.coletivos.event.model.Ranking;
import br.com.coletivos.event.repository.CompeticaoRepository;
import br.com.coletivos.member.repository.MembroRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class CompeticaoService {
  private final CompeticaoRepository competicaoRepository;
  private final MembroRepository membroRepository;

  public CompeticaoService(CompeticaoRepository competicaoRepository, MembroRepository membroRepository) {
    this.competicaoRepository = competicaoRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public Competicao criar(CriarCompeticaoDto dto) {
    var competicao = Competicao.builder()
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
      .tipoCompeticao(dto.tipoCompeticao())
      .build();

    var ranking = Ranking.builder()
      .competicao(competicao)
      .build();

    if (dto.itensRanking() != null) {
      var itens = dto.itensRanking().stream().map(itemDto -> {
          var membro = membroRepository.findById(itemDto.membroId())
                  .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + itemDto.membroId()));

          return ItemRanking.builder()
                  .ranking(ranking)
                  .membro(membro)
                  .posicao(itemDto.posicao())
                  .pontuacao(itemDto.pontuacao())
                  .build();
      }).toList();
      
      ranking.setItens(itens);
    }

    competicao.setRanking(ranking);

    return competicaoRepository.save(competicao);
  }

  @Transactional
  public Competicao atualizar(UUID id, AtualizarCompeticaoDto dto) {
    var competicao = competicaoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Competição não encontrada com ID: " + id));

    competicao.setNome(dto.nome());
    competicao.setDescricao(dto.descricao());
    competicao.setLocalizacao(dto.localizacao());
    competicao.setDataInicio(dto.dataInicio());
    competicao.setDataFim(dto.dataFim());
    competicao.setHoraInicio(dto.horaInicio());
    competicao.setHoraFim(dto.horaFim());
    competicao.setLinkExterno(dto.linkExterno());
    competicao.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    competicao.setVisibilidadePublico(dto.visibilidadePublico());
    competicao.setStatusExecucao(dto.statusExecucao());
    competicao.setTipoCompeticao(dto.tipoCompeticao());

    // Garante que o ranking existe
    if (competicao.getRanking() == null) {
        competicao.setRanking(Ranking.builder().competicao(competicao).build());
    }

    var ranking = competicao.getRanking();
    ranking.getItens().clear();

    if (dto.itensRanking() != null) {
      var novosItens = dto.itensRanking().stream().map(itemDto -> {
          var membro = membroRepository.findById(itemDto.membroId())
                  .orElseThrow(() -> new EntityNotFoundException("Membro não encontrado com ID: " + itemDto.membroId()));

          return ItemRanking.builder()
                  .ranking(ranking)
                  .membro(membro)
                  .posicao(itemDto.posicao())
                  .pontuacao(itemDto.pontuacao())
                  .build();
      }).toList();
      ranking.getItens().addAll(novosItens);
    }

    return competicaoRepository.save(competicao);
  }
}
