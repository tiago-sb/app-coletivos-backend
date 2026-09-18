package br.com.coletivos.affiliation.service;

import br.com.coletivos.affiliation.dto.FiliacaoDto;
import br.com.coletivos.affiliation.model.Filiacao;
import br.com.coletivos.affiliation.repository.FiliacaoRepository;
import br.com.coletivos.collective.service.ColetivoService;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.affiliation.dto.FiliacaoResponseDto;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class FiliacaoService {
  private final FiliacaoRepository filiacaoRepository;
  private final MembroRepository membroRepository;
  private final ColetivoService coletivoService;

  public FiliacaoService(FiliacaoRepository filiacaoRepository, MembroRepository membroRepository,
      ColetivoService coletivoService) {
    this.filiacaoRepository = filiacaoRepository;
    this.membroRepository = membroRepository;
    this.coletivoService = coletivoService;
  }

  public List<FiliacaoResponseDto> listarTodas() {
    return filiacaoRepository.findAll()
        .stream()
        .map(this::mapearParaDto)
        .toList();
  }

  public List<FiliacaoResponseDto> listarPorColetivo(UUID coletivoId) {
    return filiacaoRepository.findByColetivoId(coletivoId)
        .stream()
        .map(this::mapearParaDto)
        .toList();
  }

  public List<FiliacaoResponseDto> listarPorMembro(UUID membroId) {
    return filiacaoRepository.findByMembroId(membroId)
        .stream()
        .map(this::mapearParaDto)
        .toList();
  }

  public Filiacao buscarPorId(UUID id) {
    return filiacaoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Filiação não encontrada com o ID: " + id));
  }

  public Filiacao criar(FiliacaoDto dto) {
    var membro = membroRepository.findById(dto.membroId())
        .orElseThrow(() -> new RuntimeException("Membro não encontrado com o ID: " + dto.membroId()));

    var coletivo = coletivoService.buscarPorId(dto.coletivoId());

    var filiacao = new Filiacao();
    
    filiacao.setMembro(membro);
    filiacao.setColetivo(coletivo);
    filiacao.setDataEntrada(dto.dataEntrada());
    filiacao.setDataSaida(dto.dataSaida());

    if (dto.statusAtivoInativo() != null) {
      filiacao.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return filiacaoRepository.save(filiacao);
  }

  public Filiacao atualizar(UUID id, FiliacaoDto dto) {
    var filiacao = buscarPorId(id);

    if (dto.membroId() != null && !dto.membroId().equals(filiacao.getMembro().getMembroId())) {
      var novoMembro = membroRepository.findById(dto.membroId())
          .orElseThrow(() -> new RuntimeException("Membro não encontrado com o ID: " + dto.membroId()));
      filiacao.setMembro(novoMembro);
    }

    if (dto.coletivoId() != null && !dto.coletivoId().equals(filiacao.getColetivo().getId())) {
      var novoColetivo = coletivoService.buscarPorId(dto.coletivoId());
      filiacao.setColetivo(novoColetivo);
    }

    filiacao.setDataEntrada(dto.dataEntrada());
    filiacao.setDataSaida(dto.dataSaida());

    if (dto.statusAtivoInativo() != null) {
      filiacao.setStatusAtivoInativo(dto.statusAtivoInativo());
    }

    return filiacaoRepository.save(filiacao);
  }

  public void inativar(UUID id) {
    var filiacao = buscarPorId(id);
    filiacao.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    filiacao.setDataSaida(java.time.LocalDate.now());
    
    filiacaoRepository.save(filiacao);
  }

  private FiliacaoResponseDto mapearParaDto(Filiacao f) {
    return new FiliacaoResponseDto(
        f.getId(),
        f.getMembro() != null ? f.getMembro().getMembroId() : null,
        f.getMembro() != null ? f.getMembro().getNome() : null,
        f.getColetivo() != null ? f.getColetivo().getId() : null,
        f.getColetivo() != null ? f.getColetivo().getNome() : null,
        f.getDataEntrada(),
        f.getDataSaida(),
        f.getStatusAtivoInativo()
    );
  }
}
