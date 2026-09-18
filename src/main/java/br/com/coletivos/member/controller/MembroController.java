package br.com.coletivos.member.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.member.dto.MembroResponseDto;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.service.MembroService;
import br.com.coletivos.member.dto.AtualizarMembroDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/membros")
@Tag(name = "Membro", description = "Endpoints relativos aos membros do coletivo")
public class MembroController {
  private final MembroService membroService;

  public MembroController(MembroService membroService) {
    this.membroService = membroService;
  }

  @PostMapping
  @Operation(summary = "Criar novo membro", description = "Cadastra um novo membro no sistema com senha criptografada.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Membro criado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida")
  })
  public ResponseEntity<Membro> criar(@RequestBody Membro membro) {
    var novoMembro = membroService.salvar(membro);
    return ResponseEntity.status(HttpStatus.CREATED).body(novoMembro);
  }

  @GetMapping
  @Operation(summary = "Listar todos os membros", description = "Retorna uma lista com todos os membros cadastrados.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<MembroResponseDto>> listarTodos() {
    return ResponseEntity.ok(membroService.listarTodos());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar membro por ID", description = "Retorna os dados de um membro específico pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Membro encontrado"),
    @ApiResponse(responseCode = "404", description = "Membro não encontrado")
  })
  public ResponseEntity<MembroResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(membroService.buscarPorId(id));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Deletar membro", description = "Remove um membro do sistema com base no ID informado.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Membro deletado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Membro não encontrado")
  })
  public ResponseEntity<Void> deletar(@PathVariable UUID id) {
    membroService.deletar(id);
    return ResponseEntity.noContent().build();
  }

  @PatchMapping("/{id}/desativar")
  @Operation(summary = "Desativar membro", description = "Altera o status de um membro específico para inativo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Membro desativado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Membro não encontrado")
  })
  public ResponseEntity<Void> desativar(@PathVariable UUID id) {
    membroService.desativar(id);
    return ResponseEntity.noContent().build();
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar membro", description = "Atualiza os dados de um membro existente pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Membro atualizado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida"),
    @ApiResponse(responseCode = "404", description = "Membro não encontrado")
  })
  public ResponseEntity<MembroResponseDto> atualizar(@PathVariable UUID id, @RequestBody AtualizarMembroDto membro) {
    var membroAtualizado = membroService.atualizar(id, membro);
    return ResponseEntity.ok(membroAtualizado);
  }
}