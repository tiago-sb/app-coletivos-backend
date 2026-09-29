package br.com.coletivos.affiliation.controller;

import br.com.coletivos.affiliation.dto.FiliacaoDto;
import br.com.coletivos.affiliation.model.Filiacao;
import br.com.coletivos.affiliation.service.FiliacaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.coletivos.affiliation.dto.FiliacaoResponseDto;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/filiacoes")
@Tag(name = "Afiliação (Filiação)", description = "Endpoints para gerenciamento de filiação de membros a coletivos")
public class FiliacaoController {
  private final FiliacaoService filiacaoService;

  public FiliacaoController(FiliacaoService filiacaoService) {
    this.filiacaoService = filiacaoService;
  }

  @GetMapping
  @Operation(summary = "Listar todas as filiações", description = "Retorna uma lista contendo todas as filiações cadastradas.")
  public ResponseEntity<List<FiliacaoResponseDto>> listar() {
    return ResponseEntity.ok(filiacaoService.listarTodas());
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar filiações por coletivo", description = "Retorna todas as filiações vinculadas a um coletivo específico.")
  public ResponseEntity<List<FiliacaoResponseDto>> listarPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(filiacaoService.listarPorColetivo(coletivoId));
  }

  @GetMapping("/membro/{membroId}")
  @Operation(summary = "Listar filiações por membro", description = "Retorna todas as filiações de um membro específico.")
  public ResponseEntity<List<FiliacaoResponseDto>> listarPorMembro(@PathVariable UUID membroId) {
    return ResponseEntity.ok(filiacaoService.listarPorMembro(membroId));
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar filiação por ID", description = "Retorna os detalhes de uma filiação específica através do UUID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Filiação encontrada"),
    @ApiResponse(responseCode = "404", description = "Filiação não encontrada")
  })
  public ResponseEntity<Filiacao> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(filiacaoService.buscarPorId(id));
  }

  @PostMapping
  @Operation(summary = "Criar filiação", description = "Associa um membro a um coletivo (filiação).")
  @ApiResponse(responseCode = "201", description = "Filiação criada com sucesso")
  public ResponseEntity<Filiacao> criar(@RequestBody FiliacaoDto dto) {
    var novaFiliacao = filiacaoService.criar(dto);
    return ResponseEntity.status(201).body(novaFiliacao);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar filiação", description = "Atualiza os dados de uma filiação existente.")
  @ApiResponse(responseCode = "200", description = "Filiação atualizada com sucesso")
  public ResponseEntity<Filiacao> atualizar(@PathVariable UUID id, @RequestBody FiliacaoDto dto) {
    var filiacaoAtualizada = filiacaoService.atualizar(id, dto);
    return ResponseEntity.ok(filiacaoAtualizada);
  }

  @PatchMapping("/{id}/inativar")
  @Operation(summary = "Inativar filiação", description = "Realiza a exclusão lógica da filiação, alterando o status para INATIVO e registrando a data de saída.")
  @ApiResponse(responseCode = "204", description = "Filiação inativada com sucesso")
  public ResponseEntity<Void> inativar(@PathVariable UUID id) {
    filiacaoService.inativar(id);
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/intervalo")
  @Operation(summary = "Listar filiações ativas por intervalo de datas", description = "Retorna as filiações ativas por um período.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Filiações do período retornadas com sucesso"),
    @ApiResponse(responseCode = "400", description = "Parâmetros de data ausentes ou inválidos")
  })
  public ResponseEntity<List<FiliacaoResponseDto>> listarPorIntervalo(
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
    return ResponseEntity.ok(filiacaoService.listarAtivasPorIntervaloDataEntrada(inicio, fim));
  }

  @GetMapping("/vigentes")
  @Operation(summary = "Listar filiações vigentes no intervalo", description = "Retorna as filiações ativas em uma janela de datas.")
  @ApiResponse(responseCode = "200", description = "Filiações vigentes retornadas com sucesso")
  public ResponseEntity<List<FiliacaoResponseDto>> listarVigentesNoIntervalo(
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
      @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
    return ResponseEntity.ok(filiacaoService.listarAtivasVigentesNoIntervalo(inicio, fim));
  }
}
