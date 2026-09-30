package br.com.coletivos.event.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import br.com.coletivos.event.dto.AtualizarEventoAcademicoDTO;
import br.com.coletivos.event.dto.CriarEventoAcademicoDTO;
import br.com.coletivos.event.model.Academico;
import br.com.coletivos.event.service.AcademicoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/eventos/academico")
@Tag(name = "Eventos", description = "Endpoints para gerenciamento do módulo de eventos")
public class AcademicoController {
  private final AcademicoService academicoService;

  public AcademicoController(AcademicoService academicoService) {
    this.academicoService = academicoService;
  }

  @PostMapping
  @Operation(summary = "Criar evento acadêmico", description = "Cadastra um novo evento do tipo acadêmico informando sigla, edição e prazos de submissão.")
  public ResponseEntity<Academico> criar(@RequestBody @Valid CriarEventoAcademicoDTO dto) {
    var novoAcademico = academicoService.criar(dto);
  
    return ResponseEntity.status(HttpStatus.CREATED).body(novoAcademico);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar evento acadêmico", description = "Altera os dados de um evento acadêmico existente.")
  public ResponseEntity<Academico> atualizar(
      @PathVariable UUID id, 
      @RequestBody @Valid AtualizarEventoAcademicoDTO dto) {
    var academicoAtualizado = academicoService.atualizar(id, dto);
    
    return ResponseEntity.ok(academicoAtualizado);
  }
}