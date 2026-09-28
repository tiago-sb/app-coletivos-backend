package br.com.coletivos.palette.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import br.com.coletivos.palette.service.PaletteService;
import br.com.coletivos.palette.dto.PaletteResponseDto;
import br.com.coletivos.palette.dto.PaletteRequestDto;

@RestController 
@RequestMapping("/api/palette")
@Tag (name = "Paleta", description = "Endpoints relativos às paletas de cores do sistema")
public class PaletteController {
  private final PaletteService paletteService;

  public PaletteController(PaletteService paletteService) {
    this.paletteService = paletteService;
  }

  @PostMapping
  @Operation(summary = "Criar nova paleta", description = "Cadastra uma nova paleta no sistema.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Paleta criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida")
  })
  public ResponseEntity<PaletteResponseDto> criar(@Valid @RequestBody PaletteRequestDto dto) {
    var novaPaleta = paletteService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(novaPaleta);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar paleta", description = "Atualiza os dados de uma paleta existente pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Paleta atualizada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida"),
    @ApiResponse(responseCode = "404", description = "Paleta não encontrada")
  })
  public ResponseEntity<PaletteResponseDto> alterar(@PathVariable UUID id, @Valid @RequestBody PaletteRequestDto dto) {
    var paletaAtualizada = paletteService.alterar(id, dto);
    return ResponseEntity.ok(paletaAtualizada);
  }

  @GetMapping
  @Operation(summary = "Listar todas as paletas", description = "Retorna uma lista paginada de todas as paletas.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<Page<PaletteResponseDto>> buscarTodas(Pageable pageable) {
    return ResponseEntity.ok(paletteService.buscarTodas(pageable));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar paleta por ID", description = "Retorna os dados de uma paleta específica pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Paleta encontrada"),
    @ApiResponse(responseCode = "404", description = "Paleta não encontrada")
  })
  public ResponseEntity<PaletteResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(paletteService.buscarPorId(id));
  }

  @GetMapping("/membro/{membroId}")
  @Operation(summary = "Buscar paletas por membro", description = "Retorna uma lista paginada de paletas vinculadas a um membro específico.")
  @ApiResponse(responseCode = "200", description = "Lista de paletas retornada com sucesso")
  public ResponseEntity<Page<PaletteResponseDto>> buscarPorMembro(@PathVariable UUID membroId, Pageable pageable) {
    return ResponseEntity.ok(paletteService.buscarPorMembro(membroId, pageable));
  }
}
