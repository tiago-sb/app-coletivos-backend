package br.com.coletivos.paper.service;

import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.paper.repository.PaperRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PaperService {

  private final PaperRepository paperRepository;

  public PaperService(PaperRepository paperRepository) {
    this.paperRepository = paperRepository;
  }

  public Paper salvar(Paper paper) {
    if (paper.getId() == null) {
      paper.setId(UUID.randomUUID());
    }

    return paperRepository.save(paper);
  }

  public List<Paper> listarTodos() {
    return paperRepository.findAll();
  }

  public Paper buscarPorId(UUID id) {
    return paperRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Papel não encontrado"));
  }

  public Paper atualizar(UUID id, Paper paperAtualizado) {
    var paperExistente = buscarPorId(id);

    paperExistente.setNome(paperAtualizado.getNome());
    paperExistente.setDescricao(paperAtualizado.getDescricao());

    return paperRepository.save(paperExistente);
  }

  public void deletar(UUID id) {
    paperRepository.deleteById(id);
  }
}