package br.com.coletivos.timeline.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.timeline.dto.LinhaTemporalRequestDto;
import br.com.coletivos.timeline.dto.LinhaTemporalResponseDto;
import br.com.coletivos.timeline.service.LinhaTemporalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/timeline")
@Tag(name = "Linha Temporal", description = "Endpoints para gerenciamento das linhas temporais dos coletivos")
public class LinhaTemporalController {

  private final LinhaTemporalService linhaTemporalService;

  public LinhaTemporalController(LinhaTemporalService linhaTemporalService) {
    this.linhaTemporalService = linhaTemporalService;
  }

  @PostMapping
  @Operation(summary = "Criar linha temporal", description = "Cria uma nova linha temporal vinculada a um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Linha temporal criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Coletivo já possui linha temporal ou dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo não encontrado")
  })
  public ResponseEntity<LinhaTemporalResponseDto> criar(@RequestBody @Valid LinhaTemporalRequestDto dto) {
    var response = linhaTemporalService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  @Operation(summary = "Listar todas as linhas temporais", description = "Retorna a lista de todas as linhas temporais.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<LinhaTemporalResponseDto>> listarTodas() {
    return ResponseEntity.ok(linhaTemporalService.listarTodas());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar linha temporal por ID", description = "Retorna os dados de uma linha temporal específica.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Linha temporal encontrada"),
    @ApiResponse(responseCode = "404", description = "Linha temporal não encontrada")
  })
  public ResponseEntity<LinhaTemporalResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(linhaTemporalService.buscarPorId(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Buscar linha temporal por ID do coletivo", description = "Retorna a linha temporal pertencente a um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Linha temporal encontrada"),
    @ApiResponse(responseCode = "404", description = "Linha temporal não encontrada para o coletivo informado")
  })
  public ResponseEntity<LinhaTemporalResponseDto> buscarPorColetivoId(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(linhaTemporalService.buscarPorColetivoId(coletivoId));
  }
}