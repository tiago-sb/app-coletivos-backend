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

import br.com.coletivos.publication.service.FotoService;
import br.com.coletivos.publication.model.Foto;
import br.com.coletivos.publication.dto.AtualizarFotoDto;
import br.com.coletivos.publication.dto.CriarFotoDto;

@RestController 
@RequestMapping("/api/publicacoes/fotos")
@Tag(name = "Publicações", description = "Endpoints para gerenciamento do módulo de publicações")
public class FotoController {
  private final FotoService fotoService;

  public FotoController(FotoService fotoService) {
    this.fotoService = fotoService;
  }

  @PostMapping
  @Operation(summary = "Criar uma nova foto", description = "Cadastra uma nova publicação do tipo Foto.")
  @ApiResponse(responseCode = "201", description = "Foto criada com sucesso")
  public ResponseEntity<Foto> criar(@RequestBody @Valid CriarFotoDto dto) {
    var criada = fotoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(criada);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar uma foto", description = "Atualiza os dados de uma foto existente.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Foto atualizada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Foto não encontrada")
  })
  public ResponseEntity<Foto> atualizar(@PathVariable UUID id, @RequestBody @Valid AtualizarFotoDto dto) {
    var atualizada = fotoService.atualizar(id, dto);
    return ResponseEntity.ok(atualizada);
  }
}
