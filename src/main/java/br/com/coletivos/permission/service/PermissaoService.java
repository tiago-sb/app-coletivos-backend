package br.com.coletivos.permission.service;

import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.permission.repository.PermissaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PermissaoService {

  private final PermissaoRepository permissaoRepository;

  public PermissaoService(PermissaoRepository permissaoRepository) {
    this.permissaoRepository = permissaoRepository;
  }

  public Permissao salvar(Permissao permissao) {
    if (permissao.getId() == null) {
      permissao.setId(UUID.randomUUID());
    }
    
    return permissaoRepository.save(permissao);
  }

  public List<Permissao> listarTodas() {
    return permissaoRepository.findAll();
  }

  public Permissao buscarPorId(UUID id) {
    return permissaoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Permissão não encontrada"));
  }

  public Permissao atualizar(UUID id, Permissao permissaoAtualizada) {
    Permissao permissaoExistente = buscarPorId(id);

    permissaoExistente.setNome(permissaoAtualizada.getNome());
    permissaoExistente.setDescricao(permissaoAtualizada.getDescricao());

    return permissaoRepository.save(permissaoExistente);
  }

  public void deletar(UUID id) {
    permissaoRepository.deleteById(id);
  }
}