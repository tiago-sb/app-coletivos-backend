package br.com.coletivos.publication.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import br.com.coletivos.publication.service.PublicacaoService;
import br.com.coletivos.publication.model.Publicacao;

@RestController 
@RequestMapping("/api/publicacoes")
@Tag(name = "Publicações", description = "Endpoints para gerenciamento do módulo de publicações")
public class PublicacaoController {
  private final PublicacaoService publicacaoService;

  public PublicacaoController(PublicacaoService publicacaoService) {
    this.publicacaoService = publicacaoService;
  }

  @GetMapping
  @Operation(summary = "Listar todas as publicações", description = "Retorna uma lista com todas as publicações cadastradas.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<Publicacao>> listarTodas() {
    return ResponseEntity.ok(publicacaoService.listarTodas());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar publicação por ID", description = "Retorna os detalhes de uma publicação específica pelo seu identificador.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Publicação encontrada"),
    @ApiResponse(responseCode = "404", description = "Publicação não encontrada")
  })
  public ResponseEntity<Publicacao> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(publicacaoService.buscarPorId(id));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Deletar publicação", description = "Remove uma publicação específica pelo seu identificador.")
  @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Publicação removida com sucesso"),
    @ApiResponse(responseCode = "404", description = "Publicação não encontrada")
  })
  public ResponseEntity<Void> deletar(@PathVariable UUID id) {
    publicacaoService.deletar(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar publicações por coletivo", description = "Retorna todas as publicações pertencentes a um coletivo específico.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<Publicacao>> listarPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(publicacaoService.listarPorColetivo(coletivoId));
  }

  @GetMapping("/membro/{membroId}")
  @Operation(summary = "Listar publicações por membro", description = "Retorna todas as publicações associadas a um membro específico (como autor/participante).")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<Publicacao>> listarPorMembro(@PathVariable UUID membroId) {
    return ResponseEntity.ok(publicacaoService.listarPorMembro(membroId));
  }
}
