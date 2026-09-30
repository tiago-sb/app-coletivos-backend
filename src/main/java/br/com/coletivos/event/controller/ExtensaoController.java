package br.com.coletivos.event.controller;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.event.dto.CriarEventoExtensaoDTO;
import br.com.coletivos.event.dto.AtualizarEventoExtensaoDTO;
import br.com.coletivos.event.model.EventoExtensao;
import br.com.coletivos.event.service.ExtensaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController 
@RequestMapping("/api/eventos/extensao")
@Tag(name = "Eventos", description = "Endpoints para gerenciamento do módulo de eventos")
public class ExtensaoController {

  private final ExtensaoService extensaoService;

  public ExtensaoController(ExtensaoService extensaoService) {
    this.extensaoService = extensaoService;
  }

  @PostMapping
  @Operation(summary = "Criar evento de extensão", description = "Cadastra um novo evento do tipo extensão.")
  public ResponseEntity<EventoExtensao> criar(@RequestBody @Valid CriarEventoExtensaoDTO dto) {
    var novaExtensao = extensaoService.criar(dto);
  
    return ResponseEntity.status(HttpStatus.CREATED).body(novaExtensao);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar evento de extensão", description = "Altera os dados de um evento de extensão.")
  public ResponseEntity<EventoExtensao> atualizar(
      @PathVariable UUID id, 
      @RequestBody @Valid AtualizarEventoExtensaoDTO dto) {
    var extensaoAtualizada = extensaoService.atualizar(id, dto);
    
    return ResponseEntity.ok(extensaoAtualizada);
  }
}