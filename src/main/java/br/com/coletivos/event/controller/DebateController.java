package br.com.coletivos.event.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.event.dto.AtualizarDebateDto;
import br.com.coletivos.event.dto.CriarDebateDto;
import br.com.coletivos.event.model.Debate;
import br.com.coletivos.event.service.DebateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/eventos/debates")
@Tag(name = "Eventos (Debates)", description = "Endpoints para gerenciamento de debates e debatentes")
public class DebateController {
  private final DebateService debateService;

  public DebateController(DebateService debateService) {
    this.debateService = debateService;
  }

  @PostMapping
  @Operation(summary = "Criar debate", description = "Cadastra um novo evento do tipo debate com seus respectivos debatentes.")
  public ResponseEntity<Debate> criar(@RequestBody @Valid CriarDebateDto dto) {
    var novoDebate = debateService.criar(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(novoDebate);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar debate", description = "Altera os dados de um debate existente e atualiza sua lista de debatentes.")
  public ResponseEntity<Debate> atualizar(
          @PathVariable UUID id, 
          @RequestBody @Valid AtualizarDebateDto dto) {
    var debateAtualizado = debateService.atualizar(id, dto);
    return ResponseEntity.ok(debateAtualizado);
  }
}
