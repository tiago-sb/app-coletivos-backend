package br.com.coletivos.publication.controller;

import br.com.coletivos.publication.dto.ComentarioCreateRequestDto;
import br.com.coletivos.publication.dto.ComentarioResponseDto;
import br.com.coletivos.publication.dto.ComentarioUpdateRequestDto;
import br.com.coletivos.publication.service.ComentarioService;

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
@RequestMapping("/api/publicacoes/blog/comentarios")
@Tag(name = "Comentários", description = "Endpoints para gerenciamento de comentários em publicações")
public class ComentarioController {
  private final ComentarioService comentarioService;

  public ComentarioController(ComentarioService comentarioService) {
    this.comentarioService = comentarioService;
  }

  @PostMapping
  @Operation(summary = "Criar comentário", description = "Adiciona um comentário a uma publicação.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Comentário criado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados do comentário inválidos"),
    @ApiResponse(responseCode = "404", description = "Publicação ou membro não encontrado")
  })
  public ResponseEntity<ComentarioResponseDto> criar(@RequestBody @Valid ComentarioCreateRequestDto dto) {
    var response = comentarioService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{publicacaoId}")
  @Operation(summary = "Listar comentários de uma publicação", description = "Retorna todos os comentários ativos de uma publicação.")
  @ApiResponse(responseCode = "200", description = "Lista de comentários retornada com sucesso")
  public ResponseEntity<List<ComentarioResponseDto>> listarPorPublicacao(@PathVariable UUID publicacaoId) {
    return ResponseEntity.ok(comentarioService.listarPorPublicacao(publicacaoId));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar comentário", description = "Atualiza o texto de um comentário existente.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Comentário alterado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados inválidos ou comentário inativo"),
    @ApiResponse(responseCode = "404", description = "Comentário não encontrado")
  })
  public ResponseEntity<ComentarioResponseDto> alterar(
      @PathVariable UUID id,
      @RequestBody @Valid ComentarioUpdateRequestDto dto) {
    return ResponseEntity.ok(comentarioService.alterar(id, dto));
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar comentário", description = "Marca um comentário como INATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Comentário inativado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Comentário não encontrado")
  })
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    comentarioService.inativar(id);
    return ResponseEntity.noContent().build();
  }
  
  @PatchMapping("/{id}/ativar")
  @Operation(summary = "Ativar comentário", description = "Marca um comentário como ATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "404", description = "Comentário não encontrado")
  })
  public ResponseEntity<Void> ativar(@PathVariable UUID id) {
    comentarioService.ativar(id);
    
    return ResponseEntity.noContent().build();
  }
}
