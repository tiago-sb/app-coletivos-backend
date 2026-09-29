package br.com.coletivos.publication.controller;

import br.com.coletivos.publication.dto.BlogRequestDto;
import br.com.coletivos.publication.dto.BlogResponseDto;
import br.com.coletivos.publication.service.BlogService;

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

import java.util.UUID;

@RestController
@RequestMapping("/api/publicacoes/blog")
@Tag(name = "Blog", description = "Endpoints para gerenciamento de postagens do blog do coletivo.")
public class BlogController {
  private final BlogService blogService;

  public BlogController(BlogService blogService) {
    this.blogService = blogService;
  }

  @PostMapping
  @Operation(summary = "Criar postagem", description = "Cadastra um novo post no blog do coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Postagem criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados de entrada inválidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo, evento ou membro autor não encontrado")
  })
  public ResponseEntity<BlogResponseDto> criar(@RequestBody @Valid BlogRequestDto dto) {
    var response = blogService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar postagem por ID", description = "Retorna os detalhes completos de um post do blog.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Postagem encontrada"),
    @ApiResponse(responseCode = "404", description = "Postagem não encontrada")
  })
  public ResponseEntity<BlogResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(blogService.buscarPorId(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar postagem", description = "Atualiza os dados de um post do blog.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Postagem alterada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos"),
    @ApiResponse(responseCode = "404", description = "Postagem do blog não encontrada")
  })
  public ResponseEntity<BlogResponseDto> alterar(
      @PathVariable UUID id,
      @RequestBody @Valid BlogRequestDto dto) {
    return ResponseEntity.ok(blogService.alterar(id, dto));
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar postagem", description = "Altera o status da publicação do blog para NEGADA.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Postagem inativada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Postagem não encontrada")
  })
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    blogService.inativar(id);
    
    return ResponseEntity.noContent().build();
  }
  
  @PatchMapping("/{id}/ativar")
  @Operation(summary = "Inativar postagem", description = "Altera o status da publicação do blog para ACEITA.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "404", description = "Postagem não encontrada")
  })
  public ResponseEntity<Void> ativar(@PathVariable UUID id) {
    blogService.ativar(id);
    
    return ResponseEntity.noContent().build();
  }
}
