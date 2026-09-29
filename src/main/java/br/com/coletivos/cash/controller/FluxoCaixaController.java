package br.com.coletivos.cash.controller;

import br.com.coletivos.cash.dto.FluxoCaixaRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaResponseDto;
import br.com.coletivos.cash.dto.ResumoFinanceiroDto;

import br.com.coletivos.common.model.TipoMovimentacao;

import br.com.coletivos.cash.service.FluxoCaixaService;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController 
@RequestMapping ("/api/cashflow")
@Tag (name = "Fluxo de Caixa", description = "Endpoints para gerenciamento do fluxo de caixa dos coletivos.")
public class FluxoCaixaController {
  private final FluxoCaixaService fluxoCaixaService;

  public FluxoCaixaController(FluxoCaixaService fluxoCaixaService) {
    this.fluxoCaixaService = fluxoCaixaService;
  }

  @PostMapping
  @Operation(summary = "Lançar movimentação", description = "Registra uma nova entrada ou saída no fluxo de caixa.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Movimentação lançada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados inválidos fornecidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo ou membro responsável não encontrado")
  })
  public ResponseEntity<FluxoCaixaResponseDto> criar(@RequestBody @Valid FluxoCaixaRequestDto dto) {
    var response = fluxoCaixaService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar movimentação por ID", description = "Retorna os detalhes de um lançamento ativo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Movimentação encontrada"),
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
  })
  public ResponseEntity<FluxoCaixaResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(fluxoCaixaService.buscarPorId(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar extrato por coletivo", description = "Retorna as movimentações de um coletivo.")
  @ApiResponse(responseCode = "200", description = "Extrato retornado com sucesso")
  public ResponseEntity<List<FluxoCaixaResponseDto>> listarPorColetivo(
      @PathVariable UUID coletivoId,
      @RequestParam(required = false) TipoMovimentacao tipo) {
    // se o requisitante enviar o tipo iremos realizar o filto
    if (tipo != null) {
      return ResponseEntity.ok(fluxoCaixaService.listarPorColetivoETipo(coletivoId, tipo));
    }
    
    // caso não envie o tipo da movimentação financeira
    // iremos listar as movimentações de um coletivo
    return ResponseEntity.ok(fluxoCaixaService.listarPorColetivo(coletivoId));
  }

  @GetMapping("/coletivo/{coletivoId}/resumo")
  @Operation(summary = "Obter resumo financeiro e saldo", description = "Retorna o total consolidado de entradas, saídas e o saldo atual do coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Resumo financeiro gerado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Coletivo não encontrado")
  })
  public ResponseEntity<ResumoFinanceiroDto> obterResumoFinanceiro(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(fluxoCaixaService.obterResumoFinanceiro(coletivoId));
  }

  @PatchMapping("/{id}/desativar")
  @Operation(summary = "Desativar movimentação (Exclusão Lógica)", description = "Altera o status do lançamento financeiro para INATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Movimentação desativada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
  })
  public ResponseEntity<Void> desativar(@PathVariable UUID id) {
    fluxoCaixaService.desativar(id);
    
    return ResponseEntity.noContent().build();
  }
  
  @PatchMapping("/{id}/desativar")
  @Operation(summary = "Ativar movimentação", description = "Altera o status do lançamento financeiro para ATIVO.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Movimentação desativada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Movimentação não encontrada")
  })
  public ResponseEntity<Void> ativar(@PathVariable UUID id) {
    fluxoCaixaService.ativar(id);
    
    return ResponseEntity.noContent().build();
  }
}
