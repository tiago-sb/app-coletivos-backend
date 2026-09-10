package br.com.coletivos.group.controller;

import br.com.coletivos.group.dto.GrupoDto;
import br.com.coletivos.group.model.Grupo;
import br.com.coletivos.group.service.GrupoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/grupos")
@Tag(name = "Grupos", description = "Endpoints para gerenciamento de grupos dos coletivos")
public class GrupoController {
  private final GrupoService grupoService;

  public GrupoController(GrupoService grupoService) {
    this.grupoService = grupoService;
  }

  @GetMapping
  @Operation(summary = "Listar todos os grupos", description = "Retorna uma lista contendo todos os grupos cadastrados.")
  public ResponseEntity<List<Grupo>> listar() {
    return ResponseEntity.ok(grupoService.listarTodos());
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar grupos por coletivo", description = "Retorna todos os grupos pertencentes a um coletivo específico.")
  public ResponseEntity<List<Grupo>> listarPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(grupoService.listarPorColetivo(coletivoId));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar grupo por ID", description = "Retorna os detalhes de um grupo específico através do UUID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Grupo encontrado"),
    @ApiResponse(responseCode = "404", description = "Grupo não encontrado")
  })
  public ResponseEntity<Grupo> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(grupoService.buscarPorId(id));
  }

  @PostMapping
  @Operation(summary = "Criar grupo", description = "Cadastra um novo grupo vinculado a um coletivo existente.")
  @ApiResponse(responseCode = "201", description = "Grupo criado com sucesso")
  public ResponseEntity<Grupo> criar(@RequestBody GrupoDto dto) {
    var novoGrupo = grupoService.criar(dto);
    return ResponseEntity.status(201).body(novoGrupo);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar grupo", description = "Atualiza as informações de um grupo existente.")
  @ApiResponse(responseCode = "200", description = "Grupo atualizado com sucesso")
  public ResponseEntity<Grupo> atualizar(@PathVariable UUID id, @RequestBody GrupoDto dto) {
    var grupoAtualizado = grupoService.atualizar(id, dto);
    return ResponseEntity.ok(grupoAtualizado);
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar grupo", description = "Realiza a exclusão lógica do grupo, alterando o status para INATIVO.")
  @ApiResponse(responseCode = "204", description = "Grupo inativado com sucesso")
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    grupoService.inativar(id);
    return ResponseEntity.noContent().build();
  }
}
