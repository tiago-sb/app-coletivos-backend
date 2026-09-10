package br.com.coletivos.term.controller;

import br.com.coletivos.term.dto.VigenciaDto;
import br.com.coletivos.term.model.Vigencia;
import br.com.coletivos.term.service.VigenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vigencias")
@Tag(name = "Vigências", description = "Endpoints para gerenciamento da vigência de papéis atribuídos aos vínculos")
public class VigenciaController {
  private final VigenciaService vigenciaService;

  public VigenciaController(VigenciaService vigenciaService) {
    this.vigenciaService = vigenciaService;
  }

  @GetMapping
  @Operation(summary = "Listar todas as vigências", description = "Retorna uma lista contendo todas as vigências cadastradas.")
  public ResponseEntity<List<Vigencia>> listar() {
    return ResponseEntity.ok(vigenciaService.listarTodas());
  }

  @GetMapping("/vinculo/{vinculoId}")
  @Operation(summary = "Listar vigências por vínculo", description = "Retorna todas as vigências associadas a um vínculo específico.")
  public ResponseEntity<List<Vigencia>> listarPorVinculo(@PathVariable UUID vinculoId) {
    return ResponseEntity.ok(vigenciaService.listarPorVinculo(vinculoId));
  }

  @GetMapping("/papel/{papelId}")
  @Operation(summary = "Listar vigências por papel", description = "Retorna todas as vigências que utilizam um papel específico.")
  public ResponseEntity<List<Vigencia>> listarPorPapel(@PathVariable UUID papelId) {
    return ResponseEntity.ok(vigenciaService.listarPorPapel(papelId));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar vigência por ID", description = "Retorna os detalhes de uma vigência específica através do UUID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Vigência encontrada"),
    @ApiResponse(responseCode = "404", description = "Vigência não encontrada")
  })
  public ResponseEntity<Vigencia> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(vigenciaService.buscarPorId(id));
  }

  @PostMapping
  @Operation(summary = "Criar vigência", description = "Associa um papel a um vínculo dentro de um período de vigência.")
  @ApiResponse(responseCode = "201", description = "Vigência criada com sucesso")
  public ResponseEntity<Vigencia> criar(@RequestBody VigenciaDto dto) {
    Vigencia novaVigencia = vigenciaService.criar(dto);
    return ResponseEntity.status(201).body(novaVigencia);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar vigência", description = "Atualiza os dados de uma vigência existente.")
  @ApiResponse(responseCode = "200", description = "Vigência atualizada com sucesso")
  public ResponseEntity<Vigencia> atualizar(@PathVariable UUID id, @RequestBody VigenciaDto dto) {
    Vigencia vigenciaAtualizada = vigenciaService.atualizar(id, dto);
    return ResponseEntity.ok(vigenciaAtualizada);
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar vigência", description = "Realiza a exclusão lógica da vigência, alterando o status para INATIVO e preenchendo a data fim.")
  @ApiResponse(responseCode = "204", description = "Vigência inativada com sucesso")
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    vigenciaService.inativar(id);
    return ResponseEntity.noContent().build();
  }
}
