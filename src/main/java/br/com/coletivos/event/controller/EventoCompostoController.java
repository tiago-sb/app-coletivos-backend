package br.com.coletivos.event.controller;

import br.com.coletivos.event.dto.EventoCompostoRequestDTO;
import br.com.coletivos.event.dto.EventoCompostoResponseDTO;
import br.com.coletivos.event.service.EventoCompostoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/eventos/compostos")
@Tag(name = "Eventos", description = "Endpoints para gerenciamento do módulo de eventos")
public class EventoCompostoController {
  private final EventoCompostoService eventoCompostoService;

  public EventoCompostoController(EventoCompostoService eventoCompostoService) {
    this.eventoCompostoService = eventoCompostoService;
  }

  @PostMapping
  @Operation(summary = "Criar um evento composto", description = "Cadastra um novo evento composto.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Evento composto criado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos ou subevento inexistente")
  })
  public ResponseEntity<EventoCompostoResponseDTO> criar(@RequestBody @Valid EventoCompostoRequestDTO dto) {
    var response = eventoCompostoService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar um evento composto por ID", description = "Retorna os detalhes completos de um evento composto.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Evento composto encontrado"),
    @ApiResponse(responseCode = "404", description = "Evento composto não encontrado")
  })
  public ResponseEntity<EventoCompostoResponseDTO> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(eventoCompostoService.buscarPorId(id));
  }

  @PutMapping("/{id}")
  @Operation(summary = "Alterar um evento composto", description = "Atualiza as informações gerais e a lista de subeventos do evento composto.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Evento composto alterado com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Evento composto não encontrado")
  })
  public ResponseEntity<EventoCompostoResponseDTO> alterar(
      @PathVariable UUID id,
      @RequestBody @Valid EventoCompostoRequestDTO dto) {
    return ResponseEntity.ok(eventoCompostoService.alterar(id, dto));
  }
}