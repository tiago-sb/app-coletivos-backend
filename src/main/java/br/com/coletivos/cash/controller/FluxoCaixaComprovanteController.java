package br.com.coletivos.cash.controller;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaComprovanteResponseDto;

import br.com.coletivos.cash.service.FluxoCaixaComprovanteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cashflow/movement")
@Tag(name = "Fluxo de Caixa", description = "Endpoints para gerenciamento do fluxo de caixa (entradas, saídas, saldos e comprovantes)")
public class FluxoCaixaComprovanteController {
  private final FluxoCaixaComprovanteService comprovanteService;

  public FluxoCaixaComprovanteController(FluxoCaixaComprovanteService comprovanteService) {
    this.comprovanteService = comprovanteService;
  }

  @PostMapping("/{fluxoCaixaId}/comprovantes")
  @Operation(summary = "Adicionar comprovante", description = "Anexa uma URL de comprovante/recibo a uma movimentação financeira.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Comprovante anexado com sucesso"),
    @ApiResponse(responseCode = "404", description = "Movimentação financeira não encontrada")
  })
  public ResponseEntity<FluxoCaixaComprovanteResponseDto> adicionarComprovante(
      @PathVariable UUID fluxoCaixaId,
      @RequestBody @Valid FluxoCaixaComprovanteRequestDto dto) {
    var response = comprovanteService.adicionarComprovante(fluxoCaixaId, dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{fluxoCaixaId}/comprovantes")
  @Operation(summary = "Listar comprovantes de um lançamento", description = "Retorna a lista de comprovantes anexados a uma movimentação.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<FluxoCaixaComprovanteResponseDto>> listarComprovantes(@PathVariable UUID fluxoCaixaId) {
    return ResponseEntity.ok(comprovanteService.listarPorFluxoCaixa(fluxoCaixaId));
  }

  @DeleteMapping("/{fluxoCaixaId}/comprovantes/{comprovanteId}")
  @Operation(summary = "Deletar um comprovante específico", description = "Remove individualmente um único comprovante vinculado a uma movimentação.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Comprovante removido com sucesso"),
    @ApiResponse(responseCode = "404", description = "Movimentação ou comprovante não encontrado")
  })
  public ResponseEntity<Void> deletarComprovante(
      @PathVariable UUID fluxoCaixaId,
      @PathVariable UUID comprovanteId) {
    comprovanteService.deletarComprovante(fluxoCaixaId, comprovanteId);
    
    return ResponseEntity.noContent().build();
  }
}
