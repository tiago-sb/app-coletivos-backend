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

import br.com.coletivos.publication.service.AtaService;
import br.com.coletivos.publication.dto.AtualizarAtaDto;
import br.com.coletivos.publication.dto.CriarAtaDto;
import br.com.coletivos.publication.model.Ata;

@RestController 
@RequestMapping("/api/publicacoes/atas")
@Tag(name = "Publicações", description = "Endpoints para gerenciamento do módulo de publicações")
public class AtaController {
  private final AtaService ataService;

  public AtaController(AtaService ataService) {
    this.ataService = ataService;
  }

  @PostMapping
  @Operation(summary = "Criar uma nova ata", description = "Cadastra uma nova publicação do tipo Ata.")
  @ApiResponse(responseCode = "201", description = "Ata criada com sucesso")
  public ResponseEntity<Ata> criar(@RequestBody @Valid CriarAtaDto dto) {
    var criada = ataService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(criada);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar uma ata", description = "Atualiza os dados de uma ata existente.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Ata atualizada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Ata não encontrada")
  })
  public ResponseEntity<Ata> atualizar(@PathVariable UUID id, @RequestBody @Valid AtualizarAtaDto dto) {
    var atualizada = ataService.atualizar(id, dto);
    return ResponseEntity.ok(atualizada);
  }
}
