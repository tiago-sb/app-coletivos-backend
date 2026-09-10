package br.com.coletivos.term.service;

import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.paper.repository.PaperRepository;
import br.com.coletivos.term.dto.VigenciaDto;
import br.com.coletivos.term.model.Vigencia;
import br.com.coletivos.term.repository.VigenciaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class VigenciaService {
  private final VigenciaRepository vigenciaRepository;
  private final VinculoRepository vinculoRepository;
  private final PaperRepository paperRepository;

  public VigenciaService(VigenciaRepository vigenciaRepository, VinculoRepository vinculoRepository,
      PaperRepository paperRepository) {
    this.vigenciaRepository = vigenciaRepository;
    this.vinculoRepository = vinculoRepository;
    this.paperRepository = paperRepository;
  }

  public List<Vigencia> listarTodas() {
    return vigenciaRepository.findAll();
  }

  public List<Vigencia> listarPorVinculo(UUID vinculoId) {
    return vigenciaRepository.findByVinculoId(vinculoId);
  }

  public List<Vigencia> listarPorPapel(UUID papelId) {
    return vigenciaRepository.findByPapelId(papelId);
  }

  public Vigencia buscarPorId(UUID id) {
    return vigenciaRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Vigência não encontrada com o ID: " + id));
  }

  public Vigencia criar(VigenciaDto dto) {
    var vinculo = vinculoRepository.findById(dto.vinculoId())
        .orElseThrow(() -> new RuntimeException("Vínculo não encontrado com o ID: " + dto.vinculoId()));

    var papel = paperRepository.findById(dto.papelId())
        .orElseThrow(() -> new RuntimeException("Papel não encontrado com o ID: " + dto.papelId()));

    var vigencia = new Vigencia();
    vigencia.setId(UUID.randomUUID());
    vigencia.setVinculo(vinculo);
    vigencia.setPapel(papel);
    vigencia.setDataInicio(dto.dataInicio());
    vigencia.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      vigencia.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return vigenciaRepository.save(vigencia);
  }

  public Vigencia atualizar(UUID id, VigenciaDto dto) {
    Vigencia vigencia = buscarPorId(id);

    if (dto.vinculoId() != null && !dto.vinculoId().equals(vigencia.getVinculo().getId())) {
      var novoVinculo = vinculoRepository.findById(dto.vinculoId())
          .orElseThrow(() -> new RuntimeException("Vínculo não encontrado com o ID: " + dto.vinculoId()));
      vigencia.setVinculo(novoVinculo);
    }

    if (dto.papelId() != null && !dto.papelId().equals(vigencia.getPapel().getId())) {
      var novoPapel = paperRepository.findById(dto.papelId())
          .orElseThrow(() -> new RuntimeException("Papel não encontrado com o ID: " + dto.papelId()));
      vigencia.setPapel(novoPapel);
    }

    vigencia.setDataInicio(dto.dataInicio());
    vigencia.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      vigencia.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return vigenciaRepository.save(vigencia);
  }

  public void inativar(UUID id) {
    Vigencia vigencia = buscarPorId(id);
    vigencia.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    vigencia.setDataFim(LocalDate.now());
    
    vigenciaRepository.save(vigencia);
  }
}
