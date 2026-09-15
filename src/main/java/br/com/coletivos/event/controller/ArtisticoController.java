package br.com.coletivos.event.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.event.dto.AtualizarArtisticoDto;
import br.com.coletivos.event.dto.CriarArtisticoDto;
import br.com.coletivos.event.model.Artistico;
import br.com.coletivos.event.service.ArtisticoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/eventos/artisticos")
@Tag(name = "Eventos (Artísticos)", description = "Endpoints para gerenciamento de eventos artísticos")
public class ArtisticoController {
  private final ArtisticoService artisticoService;

  public ArtisticoController(ArtisticoService artisticoService) {
    this.artisticoService = artisticoService;
  }

  @PostMapping
  @Operation(summary = "Criar evento artístico", description = "Cadastra um novo evento do tipo artístico junto com seus artistas.")
  public ResponseEntity<Artistico> criar(@RequestBody @Valid CriarArtisticoDto dto) {
    var novoArtistico = artisticoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(novoArtistico);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar evento artístico", description = "Altera os dados de um evento artístico existente.")
  public ResponseEntity<Artistico> atualizar(
          @PathVariable UUID id, 
          @RequestBody @Valid AtualizarArtisticoDto dto) {
    var artisticoAtualizado = artisticoService.atualizar(id, dto);
    return ResponseEntity.ok(artisticoAtualizado);
  }
}
