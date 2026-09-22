package br.com.coletivos.publication.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import br.com.coletivos.publication.service.ArtigoService;
import br.com.coletivos.publication.model.Artigo;
import br.com.coletivos.publication.dto.AtualizarArtigoDto;
import br.com.coletivos.publication.dto.CriarArtigoDto;

@RestController 
@RequestMapping("/api/publicacoes/artigos")
@Tag(name = "Publicações", description = "Endpoints para gerenciamento do módulo de publicações")
public class ArtigoController {
  private final ArtigoService artigoService;

  public ArtigoController(ArtigoService artigoService) {
    this.artigoService = artigoService;
  }

  @PostMapping
  @Operation(summary = "Criar um novo artigo", description = "Cadastra uma nova publicação do tipo Artigo.")
  @ApiResponse(responseCode = "201", description = "Artigo criado com sucesso")
  public ResponseEntity<Artigo> criar(@RequestBody @Valid CriarArtigoDto dto) {
    var criado = artigoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(criado);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar um artigo", description = "Atualiza os dados de um artigo existente.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Artigo atualizado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Artigo não encontrado")
  })
  public ResponseEntity<Artigo> atualizar(@PathVariable UUID id, @RequestBody @Valid AtualizarArtigoDto dto) {
    var atualizado = artigoService.atualizar(id, dto);
    return ResponseEntity.ok(atualizado);
  }
}
