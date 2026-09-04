package br.com.coletivos.paper.controller;

import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.paper.service.PaperService;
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
@RequestMapping("/api/papeis")
@Tag(name = "Papel", description = "Endpoints relativos aos papéis do sistema")
public class PaperController {

  private final PaperService paperService;

  public PaperController(PaperService paperService) {
    this.paperService = paperService;
  }

  @PostMapping
  @Operation(summary = "Criar novo papel", description = "Cadastra um novo papel no sistema.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Papel criado com sucesso"),
      @ApiResponse(responseCode = "400", description = "Requisição inválida")
  })
  public ResponseEntity<Paper> criar(@RequestBody Paper paper) {
    Paper novoPaper = paperService.salvar(paper);
    return ResponseEntity.status(HttpStatus.CREATED).body(novoPaper);
  }

  @GetMapping
  @Operation(summary = "Listar todos os papéis", description = "Retorna uma lista com todos os papéis cadastrados.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<Paper>> listarTodos() {
    return ResponseEntity.ok(paperService.listarTodos());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar papel por ID", description = "Retorna os dados de um papel específico pelo ID.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Papel encontrado"),
      @ApiResponse(responseCode = "404", description = "Papel não encontrado")
  })
  public ResponseEntity<Paper> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(paperService.buscarPorId(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar papel", description = "Atualiza os dados de um papel existente pelo ID.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Papel atualizado com sucesso"),
      @ApiResponse(responseCode = "404", description = "Papel não encontrado")
  })
  public ResponseEntity<Paper> atualizar(@PathVariable UUID id, @RequestBody Paper paper) {
    Paper paperAtualizado = paperService.atualizar(id, paper);
    return ResponseEntity.ok(paperAtualizado);
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Deletar papel", description = "Remove um papel do sistema com base no ID informado.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "204", description = "Papel deletado com sucesso"),
      @ApiResponse(responseCode = "404", description = "Papel não encontrado")
  })
  public ResponseEntity<Void> deletar(@PathVariable UUID id) {
    paperService.deletar(id);
    return ResponseEntity.noContent().build();
  }
}