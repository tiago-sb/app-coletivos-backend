package br.com.coletivos.publication.controller;

import br.com.coletivos.publication.dto.AvisoRequestDTO;
import br.com.coletivos.publication.dto.AvisoResponseDTO;
import br.com.coletivos.publication.service.AvisoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/publicacoes/avisos")
@Tag(name = "Avisos", description = "Endpoints para gerenciamento de avisos de coletivos e eventos")
public class AvisoController {
  private final AvisoService avisoService;

  public AvisoController(AvisoService avisoService) {
    this.avisoService = avisoService;
  }

  @PostMapping
  @Operation(summary = "Criar aviso", description = "Publica um novo aviso no mural de um coletivo ou evento.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Aviso criado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo ou Evento não encontrado")
  })
  public ResponseEntity<AvisoResponseDTO> criar(@RequestBody @Valid AvisoRequestDTO dto) {
    var response = avisoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar aviso por ID", description = "Retorna os detalhes de um aviso específico.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Aviso encontrado"),
    @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
  })
  public ResponseEntity<AvisoResponseDTO> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(avisoService.buscarPorId(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar aviso", description = "Atualiza o título, conteúdo, prioridade, data de expiração e vinculação de um aviso.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Aviso alterado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
  })
  public ResponseEntity<AvisoResponseDTO> alterar(
      @PathVariable UUID id,
      @RequestBody @Valid AvisoRequestDTO dto) {
    return ResponseEntity.ok(avisoService.alterar(id, dto));
  }

  @PatchMapping("/{id}/fixar")
  @Operation(summary = "Alternar status de fixado", description = "Fixa ou desfixa um aviso no topo do mural.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Status de fixado alterado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Aviso não encontrado")
  })
  public ResponseEntity<AvisoResponseDTO> alternarFixado(@PathVariable UUID id) {
    return ResponseEntity.ok(avisoService.alternarFixado(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar avisos ativos do coletivo", description = "Retorna todos os avisos válidos (não expirados) de um coletivo, priorizando os fixados no topo.")
  @ApiResponse(responseCode = "200", description = "Lista de avisos retornada com sucesso")
  public ResponseEntity<List<AvisoResponseDTO>> listarAtivosPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(avisoService.listarAtivosPorColetivo(coletivoId));
  }

  @GetMapping("/coletivo/{coletivoId}/fixados")
  @Operation(summary = "Listar avisos fixados do coletivo", description = "Retorna apenas os avisos marcados como fixados e ativos para o mural principal do coletivo.")
  @ApiResponse(responseCode = "200", description = "Lista de avisos fixados retornada com sucesso")
  public ResponseEntity<List<AvisoResponseDTO>> listarFixadosPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(avisoService.listarFixadosPorColetivo(coletivoId));
  }

  @GetMapping("/evento/{eventoId}")
  @Operation(summary = "Listar avisos ativos do evento", description = "Retorna todos os avisos vinculados a um evento específico que ainda não expiraram.")
  @ApiResponse(responseCode = "200", description = "Lista de avisos do evento retornada com sucesso")
  public ResponseEntity<List<AvisoResponseDTO>> listarAtivosPorEvento(@PathVariable UUID eventoId) {
    return ResponseEntity.ok(avisoService.listarAtivosPorEvento(eventoId));
  }
}