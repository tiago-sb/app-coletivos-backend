package br.com.coletivos.group.service;

import br.com.coletivos.collective.service.ColetivoService;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.group.dto.GrupoDto;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.group.repository.GrupoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class GrupoService {
  private final GrupoRepository grupoRepository;
  private final ColetivoService coletivoService;

  public GrupoService(GrupoRepository grupoRepository, ColetivoService coletivoService) {
    this.grupoRepository = grupoRepository;
    this.coletivoService = coletivoService;
  }

  public List<Grupo> listarTodos() {
    return grupoRepository.findAll();
  }

  public List<Grupo> listarPorColetivo(UUID coletivoId) {
    return grupoRepository.findByColetivoId(coletivoId);
  }

  public Grupo buscarPorId(UUID id) {
    return grupoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Grupo não encontrado com o ID: " + id));
  }

  public Grupo criar(GrupoDto dto) {
    var coletivo = coletivoService.buscarPorId(dto.coletivoId());

    var grupo = new Grupo();
    grupo.setColetivo(coletivo);
    grupo.setNome(dto.nome());
    grupo.setDescricao(dto.descricao());

    if (dto.statusAtivoInativo() != null) {
      grupo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return grupoRepository.save(grupo);
  }

  public Grupo atualizar(UUID id, GrupoDto dto) {
    var grupo = buscarPorId(id);

    if (dto.coletivoId() != null && !dto.coletivoId().equals(grupo.getColetivo().getId())) {
      var novoColetivo = coletivoService.buscarPorId(dto.coletivoId());
      grupo.setColetivo(novoColetivo);
    }

    grupo.setNome(dto.nome());
    grupo.setDescricao(dto.descricao());

    if (dto.statusAtivoInativo() != null) {
      grupo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return grupoRepository.save(grupo);
  }

  public void inativar(UUID id) {
    var grupo = buscarPorId(id);
    grupo.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    grupoRepository.save(grupo);
  }
}
