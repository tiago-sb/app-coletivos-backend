package br.com.coletivos.event.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.event.dto.AtualizarCompeticaoDto;
import br.com.coletivos.event.dto.CriarCompeticaoDto;
import br.com.coletivos.event.model.Competicao;
import br.com.coletivos.event.service.CompeticaoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController 
@RequestMapping ("/api/eventos/competicoes")
@Tag(name = "Eventos (Competições)", description = "Endpoints para gerenciamento de competições e rankings")
public class CompeticaoController {
  private final CompeticaoService competicaoService;

  public CompeticaoController(CompeticaoService competicaoService) {
    this.competicaoService = competicaoService;
  }

  @PostMapping
  @Operation(summary = "Criar competição", description = "Cadastra um novo evento do tipo competição com seu ranking inicial.")
  public ResponseEntity<Competicao> criar(@RequestBody @Valid CriarCompeticaoDto dto) {
    var novaCompeticao = competicaoService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(novaCompeticao);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar competição", description = "Altera os dados de uma competição e atualiza o ranking/pontuações.")
  public ResponseEntity<Competicao> atualizar(
          @PathVariable UUID id, 
          @RequestBody @Valid AtualizarCompeticaoDto dto) {
    var competicaoAtualizada = competicaoService.atualizar(id, dto);
    return ResponseEntity.ok(competicaoAtualizada);
  }
}
