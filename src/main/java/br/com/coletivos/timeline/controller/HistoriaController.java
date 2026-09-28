package br.com.coletivos.timeline.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.timeline.dto.HistoriaRequestDto;
import br.com.coletivos.timeline.dto.HistoriaResponseDto;

import br.com.coletivos.timeline.service.HistoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/history")
@Tag(name = "História", description = "Endpoints para gerenciamento das histórias/marcos na linha do tempo dos coletivos")
public class HistoriaController {

  private final HistoriaService historiaService;

  public HistoriaController(HistoriaService historiaService) {
    this.historiaService = historiaService;
  }

  @PostMapping
  @Operation(summary = "Criar nova história", description = "Cadastra uma nova história associada a um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "História criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos"),
    @ApiResponse(responseCode = "404", description = "Linha temporal não encontrada")
  })
  public ResponseEntity<HistoriaResponseDto> criar(@RequestBody @Valid HistoriaRequestDto dto) {
    var response = historiaService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar história por ID", description = "Retorna os dados de uma história ativa específica.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "História encontrada"),
    @ApiResponse(responseCode = "404", description = "História não encontrada ou inativa")
  })
  public ResponseEntity<HistoriaResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(historiaService.buscarPorId(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar histórias ativas de um coletivo", description = "Retorna a linha do tempo cronológica com todas as histórias ativas de coletivo específico.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<HistoriaResponseDto>> listarAtivasPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(historiaService.listarAtivasPorColetivo(coletivoId));
  }

  @GetMapping("/timeline/{linhaTemporalId}")
  @Operation(summary = "Listar histórias ativas de uma linha temporal", description = "Retorna as histórias ativas pertencentes a uma linha temporal.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<HistoriaResponseDto>> listarAtivasPorLinhaTemporal(@PathVariable UUID linhaTemporalId) {
    return ResponseEntity.ok(historiaService.listarAtivasPorLinhaTemporal(linhaTemporalId));
  }

  @PatchMapping("/{id}/desativar")
  @Operation(summary = "Desativar história", description = "Altera o status da história para INATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "História desativada com sucesso"),
    @ApiResponse(responseCode = "404", description = "História não encontrada")
  })
  public ResponseEntity<Void> desativar(@PathVariable UUID id) {
    historiaService.desativar(id);
    return ResponseEntity.noContent().build();
  }
}