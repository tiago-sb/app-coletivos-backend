package br.com.coletivos.bond.service;

import br.com.coletivos.bond.dto.VinculoDto;
import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.group.service.GrupoService;
import br.com.coletivos.member.repository.MembroRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class VinculoService {
  private final VinculoRepository vinculoRepository;
  private final MembroRepository membroRepository;
  private final GrupoService grupoService;

  public VinculoService(VinculoRepository vinculoRepository, MembroRepository membroRepository,
      GrupoService grupoService) {
    this.vinculoRepository = vinculoRepository;
    this.membroRepository = membroRepository;
    this.grupoService = grupoService;
  }

  public List<Vinculo> listarTodos() {
    return vinculoRepository.findAll();
  }

  public List<Vinculo> listarPorGrupo(UUID grupoId) {
    return vinculoRepository.findByGrupoId(grupoId);
  }

  public List<Vinculo> listarPorMembro(UUID membroId) {
    return vinculoRepository.findByMembroIdCustom(membroId);
  }

  public Vinculo buscarPorId(UUID id) {
    return vinculoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Vínculo não encontrado com o ID: " + id));
  }

  public Vinculo criar(VinculoDto dto) {
    var membro = membroRepository.findById(dto.membroId())
        .orElseThrow(() -> new RuntimeException("Membro não encontrado com o ID: " + dto.membroId()));

    var grupo = grupoService.buscarPorId(dto.grupoId());

    var vinculo = new Vinculo();
    vinculo.setId(UUID.randomUUID());
    vinculo.setMembro(membro);
    vinculo.setGrupo(grupo);
    vinculo.setDataInicio(dto.dataInicio());
    vinculo.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      vinculo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return vinculoRepository.save(vinculo);
  }

  public Vinculo atualizar(UUID id, VinculoDto dto) {
    var vinculo = buscarPorId(id);

    if (dto.membroId() != null && !dto.membroId().equals(vinculo.getMembro().getMembroId())) {
      var novoMembro = membroRepository.findById(dto.membroId())
          .orElseThrow(() -> new RuntimeException("Membro não encontrado com o ID: " + dto.membroId()));
      vinculo.setMembro(novoMembro);
    }

    if (dto.grupoId() != null && !dto.grupoId().equals(vinculo.getGrupo().getId())) {
      var novoGrupo = grupoService.buscarPorId(dto.grupoId());
      vinculo.setGrupo(novoGrupo);
    }

    vinculo.setDataInicio(dto.dataInicio());
    vinculo.setDataFim(dto.dataFim());

    if (dto.statusAtivoInativo() != null) {
      vinculo.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return vinculoRepository.save(vinculo);
  }

  public void inativar(UUID id) {
    var vinculo = buscarPorId(id);
    vinculo.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    vinculo.setDataFim(LocalDate.now());
    
    vinculoRepository.save(vinculo);
  }
}
