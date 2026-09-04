package br.com.coletivos.permission.controller;

import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.permission.service.PermissaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/permissoes")
@Tag(name = "Permissão", description = "Endpoints relativos às permissões do sistema")
public class PermissaoController {

  private final PermissaoService permissaoService;

  public PermissaoController(PermissaoService permissaoService) {
    this.permissaoService = permissaoService;
  }

  @PostMapping
  @Operation(summary = "Criar nova permissão", description = "Cadastra uma nova permissão no sistema.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Permissão criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida")
  })
  public ResponseEntity<Permissao> criar(@RequestBody Permissao permissao) {
    Permissao novaPermissao = permissaoService.salvar(permissao);
    return ResponseEntity.status(HttpStatus.CREATED).body(novaPermissao);
  }

  @GetMapping
  @Operation(summary = "Listar todas as permissões", description = "Retorna uma lista com todas as permissões cadastradas.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<Permissao>> listarTodas() {
    return ResponseEntity.ok(permissaoService.listarTodas());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar permissão por ID", description = "Retorna os dados de uma permissão específica pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Permissão encontrada"),
    @ApiResponse(responseCode = "404", description = "Permissão não encontrada")
  })
  public ResponseEntity<Permissao> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(permissaoService.buscarPorId(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar permissão", description = "Atualiza os dados de uma permissão existente pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Permissão atualizada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Permissão não encontrada")
  })
  public ResponseEntity<Permissao> atualizar(@PathVariable UUID id, @RequestBody Permissao permissao) {
    Permissao permissaoAtualizada = permissaoService.atualizar(id, permissao);
    return ResponseEntity.ok(permissaoAtualizada);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Deletar permissão", description = "Remove uma permissão do sistema com base no ID informado.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "204", description = "Permissão deletada com sucesso"),
      @ApiResponse(responseCode = "404", description = "Permissão não encontrada")
  })
  public ResponseEntity<Void> deletar(@PathVariable UUID id) {
    permissaoService.deletar(id);
    return ResponseEntity.noContent().build();
  }
}