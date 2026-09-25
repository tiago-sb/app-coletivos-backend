package br.com.coletivos.palette.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import br.com.coletivos.palette.service.ColorService;
import br.com.coletivos.palette.dto.ColorRequestDto;
import br.com.coletivos.palette.dto.ColorResponseDto;

@RestController 
@RequestMapping("/api/color")
@Tag(name = "Cor", description = "Endpoints relativos ao cadastro e manutenção de cores")
public class ColorController {
  private final ColorService colorService;

  public ColorController(ColorService colorService) {
    this.colorService = colorService;
  }

  @PostMapping
  @Operation(summary = "Criar nova cor", description = "Cadastra uma nova cor no sistema. O campo paletaId é opcional.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Cor criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida"),
    @ApiResponse(responseCode = "404", description = "Paleta não encontrada (se o ID for informado)")
  })
  public ResponseEntity<ColorResponseDto> criar(
      @RequestParam(required = false) UUID paletaId, 
      @Valid @RequestBody ColorRequestDto dto) {
    var novaCor = colorService.criar(paletaId, dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(novaCor);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar cor", description = "Atualiza o nome e o código HEX de uma cor existente pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cor atualizada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Requisição inválida"),
    @ApiResponse(responseCode = "404", description = "Cor não encontrada")
  })
  public ResponseEntity<ColorResponseDto> alterar(
      @PathVariable UUID id, 
      @Valid @RequestBody ColorRequestDto dto) {
    var corAtualizada = colorService.alterar(id, dto);
    
    return ResponseEntity.ok(corAtualizada);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar cor por ID", description = "Retorna os dados de uma cor específica pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cor encontrada"),
    @ApiResponse(responseCode = "404", description = "Cor não encontrada")
  })
  public ResponseEntity<ColorResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(colorService.buscarPorId(id));
  }

  @GetMapping("/paleta/{paletaId}")
  @Operation(summary = "Buscar cores por paleta", description = "Retorna uma lista de cores associadas a uma paleta específica.")
  @ApiResponse(responseCode = "200", description = "Lista de cores retornada com sucesso")
  public ResponseEntity<List<ColorResponseDto>> buscarPorPaleta(@PathVariable UUID paletaId) {
    return ResponseEntity.ok(colorService.buscarPorPaleta(paletaId));
  }
}
