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

import br.com.coletivos.publication.service.RelatorioService;
import br.com.coletivos.publication.model.Relatorio;
import br.com.coletivos.publication.dto.AtualizarRelatorioDto;
import br.com.coletivos.publication.dto.CriarRelatorioDto;

@RestController 
@RequestMapping("/api/publicacoes/relatorios")
@Tag(name = "Publicações", description = "Endpoints para gerenciamento do módulo de publicações")
public class RelatorioController {
  private final RelatorioService relatorioService;

  public RelatorioController(RelatorioService relatorioService) {
    this.relatorioService = relatorioService;
  }

  @PostMapping
  @Operation(summary = "Criar um novo relatório", description = "Cadastra uma nova publicação do tipo Relatório.")
  @ApiResponse(responseCode = "201", description = "Relatório criado com sucesso")
  public ResponseEntity<Relatorio> criar(@RequestBody @Valid CriarRelatorioDto dto) {
    var criado = relatorioService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(criado);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar um relatório", description = "Atualiza os dados de um relatório existente.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Relatório atualizado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Relatório não encontrado")
  })
  public ResponseEntity<Relatorio> atualizar(@PathVariable UUID id, @RequestBody @Valid AtualizarRelatorioDto dto) {
    var atualizado = relatorioService.atualizar(id, dto);
    return ResponseEntity.ok(atualizado);
  }
}
