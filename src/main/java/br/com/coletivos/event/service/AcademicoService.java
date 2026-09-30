package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.dto.CriarEventoAcademicoDTO;
import br.com.coletivos.event.dto.AtualizarEventoAcademicoDTO;
import br.com.coletivos.event.model.Academico;

import br.com.coletivos.event.repository.AcademicoRepository;
import br.com.coletivos.group.repository.GrupoRepository;
import br.com.coletivos.paper.repository.PaperRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class AcademicoService {
  private final AcademicoRepository academicoRepository;
  private final GrupoRepository grupoRepository;
  private final PaperRepository paperRepository;

  public AcademicoService(AcademicoRepository academicoRepository, 
    GrupoRepository grupoRepository, PaperRepository paperRepository) {
    
    this.academicoRepository = academicoRepository;
    this.grupoRepository = grupoRepository;
    this.paperRepository = paperRepository;
  }

  @Transactional 
  public Academico criar(CriarEventoAcademicoDTO dto) {
    var academico = Academico.builder()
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
      .edicao(dto.edicao())
      .sigla(dto.sigla())
      .instituicaoOrganizadora(dto.instituicaoOrganizadora())
      .dataLimiteSubmissao(dto.dataLimiteSubmissao())
      .taxaInscricao(dto.taxaInscricao())
      .build();

      
    if (dto.grupoOrigemId() != null) {
      academico.setGrupoOrigem(grupoRepository.getReferenceById(dto.grupoOrigemId()));
    }

    if (dto.papelOrigemId() != null) {
      academico.setPapelOrigem(paperRepository.getReferenceById(dto.papelOrigemId()));
    }
    if (dto.grupoAlvoId() != null) {
      academico.setGrupoAlvo(grupoRepository.getReferenceById(dto.grupoAlvoId()));
    }
    if (dto.papelAlvoId() != null) {
      academico.setPapelAlvo(paperRepository.getReferenceById(dto.papelAlvoId()));
    }
    
    return academicoRepository.save(academico);
  }

  @Transactional
  public Academico atualizar(UUID id, AtualizarEventoAcademicoDTO dto) {
    var academico = academicoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Evento acadêmico não encontrado com ID: " + id));

    academico.setNome(dto.nome());
    academico.setDescricao(dto.descricao());
    academico.setLocalizacao(dto.localizacao());
    academico.setDataInicio(dto.dataInicio());
    academico.setDataFim(dto.dataFim());
    academico.setHoraInicio(dto.horaInicio());
    academico.setHoraFim(dto.horaFim());
    academico.setLinkExterno(dto.linkExterno());
    academico.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    academico.setVisibilidadePublico(dto.visibilidadePublico());
    academico.setStatusExecucao(dto.statusExecucao());
    academico.setEdicao(dto.edicao());
    academico.setSigla(dto.sigla());
    academico.setInstituicaoOrganizadora(dto.instituicaoOrganizadora());
    academico.setDataLimiteSubmissao(dto.dataLimiteSubmissao());
    academico.setTaxaInscricao(dto.taxaInscricao());

    academico.setGrupoOrigem(dto.grupoOrigemId() != null ? grupoRepository.getReferenceById(dto.grupoOrigemId()) : null);
    academico.setPapelOrigem(dto.papelOrigemId() != null ? paperRepository.getReferenceById(dto.papelOrigemId()) : null);
    academico.setGrupoAlvo(dto.grupoAlvoId() != null ? grupoRepository.getReferenceById(dto.grupoAlvoId()) : null);
    academico.setPapelAlvo(dto.papelAlvoId() != null ? paperRepository.getReferenceById(dto.papelAlvoId()) : null);

    return academicoRepository.save(academico);
  }
}