package br.com.coletivos.art.service;

import br.com.coletivos.art.dto.MaterialGraficoRequestDTO;
import br.com.coletivos.art.dto.MaterialGraficoResponseDTO;
import br.com.coletivos.art.model.MaterialGrafico;
import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.art.repository.MaterialGraficoRepository;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.event.repository.EventRepository;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.publication.repository.PublicacaoRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class MaterialGraficoService {

  private final MaterialGraficoRepository materialGraficoRepository;
  private final ColetivoRepository coletivoRepository;
  private final EventRepository eventRepository;
  private final PublicacaoRepository publicacaoRepository;
  private final MembroRepository membroRepository;

  public MaterialGraficoService(
      MaterialGraficoRepository materialGraficoRepository,
      ColetivoRepository coletivoRepository,
      EventRepository eventRepository,
      PublicacaoRepository publicacaoRepository,
      MembroRepository membroRepository) {

    this.materialGraficoRepository = materialGraficoRepository;
    this.coletivoRepository = coletivoRepository;
    this.eventRepository = eventRepository;
    this.publicacaoRepository = publicacaoRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public MaterialGraficoResponseDTO criar(MaterialGraficoRequestDTO dto) {
    var coletivo = coletivoRepository.findById(dto.coletivoId())
      .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));

    var material = MaterialGrafico.builder()
      .coletivo(coletivo)
      .titulo(dto.titulo())
      .descricao(dto.descricao())
      .tipoMaterial(dto.tipoMaterial())
      .formato(dto.formato())
      .urlArquivo(dto.urlArquivo())
      .urlArquivoFonte(dto.urlArquivoFonte())
      .statusAtivoInativo(StatusAtivoInativo.ATIVO)
      .build();

    vincularEntidadesOpcionais(material, dto);

    var salvo = materialGraficoRepository.save(material);
    return fromEntity(salvo);
  }

  @Transactional(readOnly = true)
  public MaterialGraficoResponseDTO buscarPorId(UUID id) {
    var material = materialGraficoRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Material gráfico não encontrado com ID: " + id));
    
      return fromEntity(material);
  }

  @Transactional(readOnly = true)
  public List<MaterialGraficoResponseDTO> listarAtivosPorColetivo(UUID coletivoId) {
    if (!coletivoRepository.existsById(coletivoId)) {
      throw new IllegalArgumentException("Coletivo não encontrado com ID: " + coletivoId);
    }

    return materialGraficoRepository
      .findByColetivoIdAndStatusAtivoInativoOrderByDataCriacaoDesc(coletivoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(material -> fromEntity(material))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<MaterialGraficoResponseDTO> listarPorColetivoETipo(UUID coletivoId, TipoMaterialGrafico tipo) {
    return materialGraficoRepository
      .findByColetivoIdAndTipoMaterialAndStatusAtivoInativoOrderByDataCriacaoDesc(coletivoId, tipo, StatusAtivoInativo.ATIVO)
      .stream()
      .map(material -> fromEntity(material))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<MaterialGraficoResponseDTO> listarPorEvento(UUID eventoId) {
    return materialGraficoRepository.findByEventoIdAndStatusAtivoInativo(eventoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(material -> fromEntity(material))
      .toList();
  }

  @Transactional(readOnly = true)
  public List<MaterialGraficoResponseDTO> listarPorPublicacao(UUID publicacaoId) {
    return materialGraficoRepository.findByPublicacaoIdAndStatusAtivoInativo(publicacaoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(material -> fromEntity(material))
      .toList();
  }

  @Transactional(readOnly = true)
  public Page<MaterialGraficoResponseDTO> buscarPaginado(UUID coletivoId, String termo, Pageable pageable) {
    return materialGraficoRepository
      .buscarPorTermoEColetivo(coletivoId, termo, StatusAtivoInativo.ATIVO, pageable)
      .map(material -> fromEntity(material));
  }

  @Transactional
  public MaterialGraficoResponseDTO atualizar(UUID id, MaterialGraficoRequestDTO dto) {
    var material = materialGraficoRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Material gráfico não encontrado com ID: " + id));

    if (!material.getColetivo().getId().equals(dto.coletivoId())) {
      var novoColetivo = coletivoRepository.findById(dto.coletivoId())
          .orElseThrow(() -> new IllegalArgumentException("Coletivo não encontrado com ID: " + dto.coletivoId()));
      
      material.setColetivo(novoColetivo);
    }

    material.setTitulo(dto.titulo());
    material.setDescricao(dto.descricao());
    material.setTipoMaterial(dto.tipoMaterial());
    material.setFormato(dto.formato());
    material.setUrlArquivo(dto.urlArquivo());
    material.setUrlArquivoFonte(dto.urlArquivoFonte());

    vincularEntidadesOpcionais(material, dto);

    var atualizado = materialGraficoRepository.save(material);
    return fromEntity(atualizado);
  }

  @Transactional
  public void inativar(UUID id) {
    var material = materialGraficoRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Material gráfico não encontrado com ID: " + id));
    material.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    materialGraficoRepository.save(material);
  }

  @Transactional
  public void excluir(UUID id) {
    var material = materialGraficoRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Material gráfico não encontrado com ID: " + id));
    
    materialGraficoRepository.delete(material);
  }

  private void vincularEntidadesOpcionais(MaterialGrafico material, MaterialGraficoRequestDTO dto) {
    if (dto.eventoId() != null) {
      var evento = eventRepository.findById(dto.eventoId())
        .orElseThrow(() -> new IllegalArgumentException("Evento não encontrado com ID: " + dto.eventoId()));
      material.setEvento(evento);
    } else {
      material.setEvento(null);
    }

    if (dto.publicacaoId() != null) {
      var publicacao = publicacaoRepository.findById(dto.publicacaoId())
        .orElseThrow(() -> new IllegalArgumentException("Publicação não encontrada com ID: " + dto.publicacaoId()));
      material.setPublicacao(publicacao);
    } else {
      material.setPublicacao(null);
    }

    if (dto.designerResponsavelId() != null) {
      var designer = membroRepository.findById(dto.designerResponsavelId())
        .orElseThrow(() -> new IllegalArgumentException("Membro designer não encontrado com ID: " + dto.designerResponsavelId()));
      material.setDesignerResponsavel(designer);
    } else {
      material.setDesignerResponsavel(null);
    }
  }

  public static MaterialGraficoResponseDTO fromEntity(MaterialGrafico entity) {
    return new MaterialGraficoResponseDTO(
      entity.getId(),
      entity.getColetivo() != null ? entity.getColetivo().getId() : null,
      entity.getColetivo() != null ? entity.getColetivo().getNome() : null,
      entity.getEvento() != null ? entity.getEvento().getId() : null,
      entity.getEvento() != null ? entity.getEvento().getNome() : null,
      entity.getPublicacao() != null ? entity.getPublicacao().getId() : null,
      entity.getPublicacao() != null ? entity.getPublicacao().getTitulo() : null,
      entity.getDesignerResponsavel() != null ? entity.getDesignerResponsavel().getMembroId() : null,
      entity.getDesignerResponsavel() != null ? entity.getDesignerResponsavel().getNome() : null,
      entity.getTitulo(),
      entity.getDescricao(),
      entity.getTipoMaterial(),
      entity.getFormato(),
      entity.getUrlArquivo(),
      entity.getUrlArquivoFonte(),
      entity.getStatusAtivoInativo(),
      entity.getDataCriacao()
    );
  }
}