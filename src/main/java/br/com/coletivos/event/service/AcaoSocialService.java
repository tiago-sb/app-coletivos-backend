package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.dto.AtualizarAcaoSocialDto;
import br.com.coletivos.event.dto.CriarAcaoSocialDto;
import br.com.coletivos.event.model.AcaoSocial;
import br.com.coletivos.event.repository.AcaoSocialRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class AcaoSocialService {
  private final AcaoSocialRepository acaoSocialRepository;

  public AcaoSocialService(AcaoSocialRepository acaoSocialRepository) {
    this.acaoSocialRepository = acaoSocialRepository;
  }

  @Transactional
  public AcaoSocial criar(CriarAcaoSocialDto dto) {
    var acaoSocial = AcaoSocial.builder()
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
            .publicoAlvo(dto.publicoAlvo())
            .build();

    return acaoSocialRepository.save(acaoSocial);
  }

  @Transactional
  public AcaoSocial atualizar(UUID id, AtualizarAcaoSocialDto dto) {
    var acaoSocial = acaoSocialRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Ação Social não encontrada com ID: " + id));

    acaoSocial.setNome(dto.nome());
    acaoSocial.setDescricao(dto.descricao());
    acaoSocial.setLocalizacao(dto.localizacao());
    acaoSocial.setDataInicio(dto.dataInicio());
    acaoSocial.setDataFim(dto.dataFim());
    acaoSocial.setHoraInicio(dto.horaInicio());
    acaoSocial.setHoraFim(dto.horaFim());
    acaoSocial.setLinkExterno(dto.linkExterno());
    acaoSocial.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    acaoSocial.setVisibilidadePublico(dto.visibilidadePublico());
    acaoSocial.setStatusExecucao(dto.statusExecucao());
    acaoSocial.setPublicoAlvo(dto.publicoAlvo());

    return acaoSocialRepository.save(acaoSocial);
  }
}
