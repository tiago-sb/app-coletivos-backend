package br.com.coletivos.complaint.service;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.complaint.dto.DenunciaImagemResponseDto;
import br.com.coletivos.complaint.dto.DenunciaRequestDto;
import br.com.coletivos.complaint.dto.DenunciaResponseDto;
import br.com.coletivos.complaint.model.Denuncia;
import br.com.coletivos.complaint.model.DenunciaImagem;
import br.com.coletivos.complaint.repository.DenunciaImagemRepository;
import br.com.coletivos.complaint.repository.DenunciaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DenunciaService {
  private final DenunciaRepository denunciaRepository;
  private final DenunciaImagemRepository denunciaImagemRepository;

  public DenunciaService(
      DenunciaRepository denunciaRepository,
      DenunciaImagemRepository denunciaImagemRepository) {
    
    this.denunciaRepository = denunciaRepository;
    this.denunciaImagemRepository = denunciaImagemRepository;
  }

  @Transactional
  public DenunciaResponseDto criar(DenunciaRequestDto dto) {
    var denuncia = new Denuncia();
    denuncia.setTitulo(dto.titulo());
    denuncia.setConteudo(dto.conteudo());
    denuncia.setData(LocalDateTime.now());
    denuncia.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    var denunciaSalva = denunciaRepository.save(denuncia);

    List<DenunciaImagemResponseDto> imagensResponse = new ArrayList<>();

    // Processa e salva imagens somente se forem fornecidas na requisição
    if (dto.urlImages() != null && !dto.urlImages().isEmpty()) {
      var imagens = dto.urlImages().stream().map(url -> {
        var img = new DenunciaImagem();
        img.setDenuncia(denunciaSalva);
        img.setUrlImagem(url);
        
        return img;
      }).toList();

      var imagensSalvas = denunciaImagemRepository.saveAll(imagens);

      imagensResponse = imagensSalvas.stream()
        .map(imagem -> DenunciaImagemService.fromEntity(imagem))
        .toList();
    }

    return fromEntity(denunciaSalva, imagensResponse);
  }

  @Transactional(readOnly = true)
  public DenunciaResponseDto buscarPorId(UUID id) {
    var denuncia = denunciaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
      .orElseThrow(() -> new IllegalArgumentException("Denúncia não encontrada com ID: " + id));

    var imagens = denunciaImagemRepository.findByDenunciaId(id).stream()
      .map(imagem -> DenunciaImagemService.fromEntity(imagem))
      .toList();

    return fromEntity(denuncia, imagens);
  }

  @Transactional(readOnly = true)
  public List<DenunciaResponseDto> listarTodasAtivas() {
    return denunciaRepository.findByStatusAtivoInativoOrderByDataDesc(StatusAtivoInativo.ATIVO).stream()
      .map(denuncia -> {
        var imagens = denunciaImagemRepository.findByDenunciaId(denuncia.getId()).stream()
          .map(imagem -> DenunciaImagemService.fromEntity(imagem))
          .toList();

        return fromEntity(denuncia, imagens);
      })
      .toList();
  }

  @Transactional
  public void desativar(UUID id) {
    var denuncia = denunciaRepository.findByIdAndStatusAtivoInativo(id, StatusAtivoInativo.ATIVO)
      .orElseThrow(() -> new IllegalArgumentException("Denúncia não encontrada com ID: " + id));

    denuncia.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    denunciaRepository.save(denuncia);
  }

  @Transactional
  public void deletarImagem(UUID denunciaId, UUID imagemId) {
    var imagem = denunciaImagemRepository.findByIdAndDenunciaId(imagemId, denunciaId)
      .orElseThrow(() -> new IllegalArgumentException(
        "Imagem não encontrada com ID: " + imagemId + " para a denúncia: " + denunciaId));

    denunciaImagemRepository.delete(imagem);
  }

  public static DenunciaResponseDto fromEntity(Denuncia denuncia, List<DenunciaImagemResponseDto> imagens) {
    return new DenunciaResponseDto(
        denuncia.getId(),
        denuncia.getTitulo(),
        denuncia.getConteudo(),
        denuncia.getData(),
        denuncia.getStatusAtivoInativo(),
        imagens
    );
  }
}
