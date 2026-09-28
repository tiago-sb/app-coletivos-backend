package br.com.coletivos.complaint.service;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.complaint.dto.DenunciaImagemRequestDto;
import br.com.coletivos.complaint.dto.DenunciaImagemResponseDto;
import br.com.coletivos.complaint.model.DenunciaImagem;
import br.com.coletivos.complaint.repository.DenunciaImagemRepository;
import br.com.coletivos.complaint.repository.DenunciaRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class DenunciaImagemService {

  private final DenunciaImagemRepository denunciaImagemRepository;
  private final DenunciaRepository denunciaRepository;

  public DenunciaImagemService(
      DenunciaImagemRepository denunciaImagemRepository,
      DenunciaRepository denunciaRepository) {
    this.denunciaImagemRepository = denunciaImagemRepository;
    this.denunciaRepository = denunciaRepository;
  }

  @Transactional
  public DenunciaImagemResponseDto adicionarImagem(UUID denunciaId, DenunciaImagemRequestDto dto) {
    var denuncia = denunciaRepository.findByIdAndStatusAtivoInativo(denunciaId, StatusAtivoInativo.ATIVO)
        .orElseThrow(() -> new IllegalArgumentException("Denúncia não encontrada com ID: " + denunciaId));

    var imagem = new DenunciaImagem();
    imagem.setDenuncia(denuncia);
    imagem.setUrlImagem(dto.urlImagem());

    var salva = denunciaImagemRepository.save(imagem);
    
    return fromEntity(salva);
  }

  @Transactional(readOnly = true)
  public List<DenunciaImagemResponseDto> listarPorDenuncia(UUID denunciaId) {
    // Garante que a denúncia existe e está ativa antes de listar
    if (!denunciaRepository.existsById(denunciaId)) {
      throw new IllegalArgumentException("Denúncia não encontrada com ID: " + denunciaId);
    }

    return denunciaImagemRepository.findByDenunciaId(denunciaId).stream()
      .map(imagem -> fromEntity(imagem))
      .toList();
  }

  @Transactional
  public void deletarImagem(UUID denunciaId, UUID imagemId) {
    var imagem = denunciaImagemRepository.findByIdAndDenunciaId(imagemId, denunciaId)
      .orElseThrow(() -> new IllegalArgumentException(
        "Imagem não encontrada com ID: " + imagemId + " para a denúncia: " + denunciaId));

    denunciaImagemRepository.delete(imagem);
  }

  public static DenunciaImagemResponseDto fromEntity(DenunciaImagem imagem) {
    return new DenunciaImagemResponseDto(
      imagem.getId(),
      imagem.getDenuncia().getId(),
      imagem.getUrlImagem()
    );
  }
}