package br.com.coletivos.bond.controller;

import br.com.coletivos.bond.dto.VinculoDto;
import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.service.VinculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vinculos")
@Tag(name = "Vínculos", description = "Endpoints para gerenciamento de vínculos de membros a grupos")
public class VinculoController {
  private final VinculoService vinculoService;

  public VinculoController(VinculoService vinculoService) {
    this.vinculoService = vinculoService;
  }

  @GetMapping
  @Operation(summary = "Listar todos os vínculos", description = "Retorna uma lista contendo todos os vínculos cadastrados.")
  public ResponseEntity<List<Vinculo>> listar() {
    return ResponseEntity.ok(vinculoService.listarTodos());
  }

  @GetMapping("/grupo/{grupoId}")
  @Operation(summary = "Listar vínculos por grupo", description = "Retorna todos os vínculos vinculados a um grupo específico.")
  public ResponseEntity<List<Vinculo>> listarPorGrupo(@PathVariable UUID grupoId) {
    return ResponseEntity.ok(vinculoService.listarPorGrupo(grupoId));
  }

  @GetMapping("/membro/{membroId}")
  @Operation(summary = "Listar vínculos por membro", description = "Retorna todos os vínculos de um membro específico em grupos.")
  public ResponseEntity<List<Vinculo>> listarPorMembro(@PathVariable UUID membroId) {
    return ResponseEntity.ok(vinculoService.listarPorMembro(membroId));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar vínculo por ID", description = "Retorna os detalhes de um vínculo específico através do UUID.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Vínculo encontrado"),
      @ApiResponse(responseCode = "404", description = "Vínculo não encontrado")
  })
  public ResponseEntity<Vinculo> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(vinculoService.buscarPorId(id));
  }

  @PostMapping
  @Operation(summary = "Criar vínculo", description = "Associa um membro a um grupo específico.")
  @ApiResponse(responseCode = "201", description = "Vínculo criado com sucesso")
  public ResponseEntity<Vinculo> criar(@RequestBody VinculoDto dto) {
    var novoVinculo = vinculoService.criar(dto);
    return ResponseEntity.status(201).body(novoVinculo);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar vínculo", description = "Atualiza os dados de um vínculo existente.")
  @ApiResponse(responseCode = "200", description = "Vínculo atualizado com sucesso")
  public ResponseEntity<Vinculo> atualizar(@PathVariable UUID id, @RequestBody VinculoDto dto) {
    var vinculoAtualizado = vinculoService.atualizar(id, dto);
    return ResponseEntity.ok(vinculoAtualizado);
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar vínculo", description = "Realiza a exclusão lógica do vínculo, alterando o status para INATIVO e preenchendo a data de fim.")
  @ApiResponse(responseCode = "204", description = "Vínculo inativado com sucesso")
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    vinculoService.inativar(id);
    return ResponseEntity.noContent().build();
  }
}
