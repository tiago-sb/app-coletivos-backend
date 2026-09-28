package br.com.coletivos.agenda.controller;

import br.com.coletivos.agenda.dto.ReservaRequestDTO;
import br.com.coletivos.agenda.dto.ReservaResponseDTO;
import br.com.coletivos.agenda.service.ReservaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservas")
@Tag(name = "Reserva de Agenda", description = "Endpoints para gerenciamento de reservas e compromissos das agendas dos coletivos")
public class ReservaController {
  private final ReservaService reservaService;

  public ReservaController(ReservaService reservaService) {
    this.reservaService = reservaService;
  }

  @PostMapping
  @Operation(summary = "Criar nova reserva", description = "Cria um novo agendamento ou reserva vinculado à agenda de um coletivo.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Reserva criada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados de requisição inválidos"),
    @ApiResponse(responseCode = "404", description = "Agenda, Membro ou Evento não encontrado")
  })
  public ResponseEntity<ReservaResponseDTO> criar(@RequestBody @Valid ReservaRequestDTO dto) {
    var response = reservaService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/agenda/{agendaId}")
  @Operation(summary = "Listar reservas por agenda", description = "Retorna todos os agendamentos pertencentes a uma agenda específica.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<ReservaResponseDTO>> listarPorAgenda(@PathVariable UUID agendaId) {
    return ResponseEntity.ok(reservaService.listarPorAgenda(agendaId));
  }

  @GetMapping("/coletivo/{coletivoId}")
  @Operation(summary = "Listar reservas por coletivo", description = "Retorna todos os agendamentos da agenda vinculada a um coletivo específico.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<ReservaResponseDTO>> listarPorColetivo(@PathVariable UUID coletivoId) {
    return ResponseEntity.ok(reservaService.listarPorColetivo(coletivoId));
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Deletar reserva", description = "Remove um agendamento do sistema pelo ID.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Reserva deletada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Reserva não encontrada")
  })
  public ResponseEntity<Void> deletar(@PathVariable UUID id) {
    reservaService.deletar(id);
  
    return ResponseEntity.noContent().build();
  }
}