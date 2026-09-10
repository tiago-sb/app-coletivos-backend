package br.com.coletivos.collective.controller;

import br.com.coletivos.collective.dto.ColetivoDto;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.service.ColetivoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/coletivos")
@Tag(name = "Coletivos", description = "Endpoints para gerenciamento da entidade coletivos")
public class ColetivoController {
  private final ColetivoService coletivoService;

  public ColetivoController(ColetivoService coletivoService) {
    this.coletivoService = coletivoService;
  }

  @GetMapping
  @Operation(summary = "Listar coletivos", description = "Retorna uma lista com todos os coletivos cadastrados.")
  public ResponseEntity<List<Coletivo>> listar() {
    return ResponseEntity.ok(coletivoService.listarTodos());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar coletivo por ID", description = "Retorna os dados de um coletivo específico pelo UUID.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Coletivo encontrado"),
      @ApiResponse(responseCode = "404", description = "Coletivo não encontrado")
  })
  public ResponseEntity<Coletivo> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(coletivoService.buscarPorId(id));
  }

  @PostMapping
  @Operation(summary = "Criar coletivo", description = "Cadastra um novo coletivo no sistema.")
  @ApiResponse(responseCode = "201", description = "Coletivo criado com sucesso")
  public ResponseEntity<Coletivo> criar(@RequestBody ColetivoDto dto) {
    var novoColetivo = coletivoService.criar(dto);
    return ResponseEntity.status(201).body(novoColetivo);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar coletivo", description = "Atualiza os dados de um coletivo existente.")
  @ApiResponse(responseCode = "200", description = "Coletivo atualizado com sucesso")
  public ResponseEntity<Coletivo> atualizar(@PathVariable UUID id, @RequestBody ColetivoDto dto) {
    var coletivoAtualizado = coletivoService.atualizar(id, dto);
    return ResponseEntity.ok(coletivoAtualizado);
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar coletivo", description = "Realiza a exclusão lógica do coletivo, alterando o status para INATIVO e preenchendo a data fim.")
  @ApiResponse(responseCode = "204", description = "Coletivo inativado com sucesso")
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    coletivoService.inativar(id);
    return ResponseEntity.noContent().build();
  }
}
