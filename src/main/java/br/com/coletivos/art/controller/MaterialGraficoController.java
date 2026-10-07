package br.com.coletivos.art.controller;

import br.com.coletivos.art.dto.MaterialGraficoRequestDTO;
import br.com.coletivos.art.dto.MaterialGraficoResponseDTO;
import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.art.service.MaterialGraficoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/materiais-graficos")
@Tag(name = "Materiais Gráficos", description = "Endpoints para gerenciamento das artes e identidade visual do coletivo")
public class MaterialGraficoController {

  private final MaterialGraficoService materialGraficoService;

  public MaterialGraficoController(MaterialGraficoService materialGraficoService) {
    this.materialGraficoService = materialGraficoService;
  }

  @PostMapping
  @Operation(summary = "Criar material gráfico", description = "Cadastra uma nova peça gráfica para um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Material gráfico criado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados de requisição inválidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo, Evento, Publicação ou Membro não encontrado")
  })
  public ResponseEntity<MaterialGraficoResponseDTO> criar(@RequestBody @Valid MaterialGraficoRequestDTO dto) {
    var response = materialGraficoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar por ID", description = "Retorna os detalhes de um material gráfico específico.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Material gráfico encontrado"),
    @ApiResponse(responseCode = "404", description = "Material gráfico não encontrado")
  })
  public ResponseEntity<MaterialGraficoResponseDTO> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(materialGraficoService.buscarPorId(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar materiais ativos do coletivo", description = "Retorna todas as peças gráficas ativas cadastradas para o coletivo.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<MaterialGraficoResponseDTO>> listarAtivosPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(materialGraficoService.listarAtivosPorColetivo(coletivoId));
  }

  @GetMapping("/coletivo/{coletivoId}/tipo/{tipo}")
  @Operation(summary = "Listar por tipo e coletivo", description = "Filtra os materiais gráficos de um coletivo por categoria (ex: POST_INSTAGRAM, BANNER).")
  @ApiResponse(responseCode = "200", description = "Lista por tipo retornada com sucesso")
  public ResponseEntity<List<MaterialGraficoResponseDTO>> listarPorColetivoETipo(
    @PathVariable UUID coletivoId,
    @PathVariable TipoMaterialGrafico tipo) {
    return ResponseEntity.ok(materialGraficoService.listarPorColetivoETipo(coletivoId, tipo));
  }

  @GetMapping("/evento/{eventoId}")
  @Operation(summary = "Listar materiais vinculados a um evento", description = "Retorna as artes associadas a um evento específico.")
  @ApiResponse(responseCode = "200", description = "Lista de materiais do evento retornada com sucesso")
  public ResponseEntity<List<MaterialGraficoResponseDTO>> listarPorEvento(@PathVariable UUID eventoId) {
    return ResponseEntity.ok(materialGraficoService.listarPorEvento(eventoId));
  }

  @GetMapping("/publicacao/{publicacaoId}")
  @Operation(summary = "Listar materiais vinculados a uma publicação", description = "Retorna as artes associadas a uma publicação no mural/mídia.")
  @ApiResponse(responseCode = "200", description = "Lista de materiais da publicação retornada com sucesso")
  public ResponseEntity<List<MaterialGraficoResponseDTO>> listarPorPublicacao(@PathVariable UUID publicacaoId) {
    return ResponseEntity.ok(materialGraficoService.listarPorPublicacao(publicacaoId));
  }

  @GetMapping("/coletivo/{coletivoId}/busca")
  @Operation(summary = "Buscar materiais com paginação", description = "Busca materiais gráficos filtrando por termo no título/descrição.")
  @ApiResponse(responseCode = "200", description = "Página de resultados retornada com sucesso")
  public ResponseEntity<Page<MaterialGraficoResponseDTO>> buscarPaginado(
      @PathVariable UUID coletivoId,
      @RequestParam(defaultValue = "") String termo,
      @PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.DESC) Pageable pageable) {
    return ResponseEntity.ok(materialGraficoService.buscarPaginado(coletivoId, termo, pageable));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar material gráfico", description = "Atualiza os dados e vinculações de uma peça gráfica.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Material gráfico atualizado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Material gráfico não encontrado")
  })
  public ResponseEntity<MaterialGraficoResponseDTO> atualizar(
      @PathVariable UUID id,
      @RequestBody @Valid MaterialGraficoRequestDTO dto) {
    return ResponseEntity.ok(materialGraficoService.atualizar(id, dto));
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar material gráfico", description = "Altera o status da peça gráfica para INATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Material inativado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Material gráfico não encontrado")
  })
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    materialGraficoService.inativar(id);
    return ResponseEntity.noContent().build();
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Excluir material gráfico", description = "Remove permanentemente a peça gráfica do sistema.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Material excluído com sucesso"),
    @ApiResponse(responseCode = "404", description = "Material gráfico não encontrado")
  })
  public ResponseEntity<Void> excluir(@PathVariable UUID id) {
    materialGraficoService.excluir(id);
    return ResponseEntity.noContent().build();
  }
}