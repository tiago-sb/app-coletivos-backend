package br.com.coletivos.collective.service;

import br.com.coletivos.collective.dto.ColetivoDto;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ColetivoService {
  private final ColetivoRepository coletivoRepository;

  public ColetivoService(ColetivoRepository coletivoRepository) {
    this.coletivoRepository = coletivoRepository;
  }

  public List<Coletivo> listarTodos() {
    return coletivoRepository.findAll();
  }

  public Coletivo buscarPorId(UUID id) {
    return coletivoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Coletivo não encontrado com o ID: " + id));
  }

  public Coletivo criar(ColetivoDto dto) {
    var coletivo = new Coletivo();

    coletivo.setId(UUID.randomUUID());
    coletivo.setNome(dto.nome());
    coletivo.setDescricao(dto.descricao());
    coletivo.setDataInicio(dto.dataInicio());
    coletivo.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      coletivo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return coletivoRepository.save(coletivo);
  }

  public Coletivo atualizar(UUID id, ColetivoDto dto) {
    var coletivo = buscarPorId(id);

    coletivo.setNome(dto.nome());
    coletivo.setDescricao(dto.descricao());
    coletivo.setDataInicio(dto.dataInicio());
    coletivo.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      coletivo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return coletivoRepository.save(coletivo);
  }

  public void inativar(UUID id) {
    var coletivo = buscarPorId(id);
    coletivo.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    coletivo.setDataFim(java.time.LocalDate.now());
    
    coletivoRepository.save(coletivo);
  }
}
