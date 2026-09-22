package br.com.coletivos.publication.service;

import br.com.coletivos.publication.model.Publicacao;
import br.com.coletivos.publication.repository.PublicacaoRepository;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PublicacaoService {
  private final PublicacaoRepository publicacaoRepository;

  public PublicacaoService(PublicacaoRepository publicacaoRepository) {
    this.publicacaoRepository = publicacaoRepository;
  }

  public List<Publicacao> listarTodas() {
    return publicacaoRepository.findAll();
  }

  public Publicacao buscarPorId(UUID id) {
    return publicacaoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Publicação não encontrada com o ID: " + id));
  }

  public List<Publicacao> listarPorColetivo(UUID coletivoId) {
    return publicacaoRepository.findByColetivoId(coletivoId);
  }

  public List<Publicacao> listarPorMembro(UUID membroId) {
    return publicacaoRepository.findByMembroId(membroId);
  }

  @Transactional
  public void deletar(UUID id) {
    var publicacao = buscarPorId(id);
    publicacaoRepository.delete(publicacao);
  }
}
