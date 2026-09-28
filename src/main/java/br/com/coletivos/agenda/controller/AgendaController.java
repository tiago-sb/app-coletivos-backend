package br.com.coletivos.agenda.controller;

import br.com.coletivos.agenda.dto.AgendaRequestDto;
import br.com.coletivos.agenda.dto.AgendaResponseDto;
import br.com.coletivos.agenda.service.AgendaService;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController 
@RequestMapping("/api/agendas")
@Tag(name = "Agenda", description = "Endpoints para gerenciamento das agendas dos coletivos")
public class AgendaController {
  private final AgendaService agendaService;

  public AgendaController(AgendaService agendaService) {
    this.agendaService = agendaService;
  }

  @PostMapping 
  @Operation(summary = "Criar nova agenda", description = "Cria uma agenda.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Agenda criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Coletivo já possui agenda ou dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Coletivo não encontrado")
  })
  public ResponseEntity<AgendaResponseDto> criar(@RequestBody @Valid AgendaRequestDto dto) {
    var response = agendaService.criar(dto);
  
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping
  @Operation(summary = "Listar todas as agendas", description = "Retorna uma lista com todas as agendas cadastradas.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<AgendaResponseDto>> listarTodas() {
    return ResponseEntity.ok(agendaService.listarTodas());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar agenda por ID", description = "Retorna os dados de uma agenda.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Agenda encontrada"),
    @ApiResponse(responseCode = "404", description = "Agenda não encontrada")
  })
  public ResponseEntity<AgendaResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(agendaService.buscarPorId(id));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Buscar agenda por ID do coletivo", description = "Retorna a agenda pertencente a um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Agenda encontrada"),
    @ApiResponse(responseCode = "404", description = "Agenda não encontrada para o coletivo informado")
  })
  public ResponseEntity<AgendaResponseDto> buscarPorColetivoId(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(agendaService.buscarPorColetivoId(coletivoId));
  }
}