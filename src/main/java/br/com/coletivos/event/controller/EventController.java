package br.com.coletivos.event.controller;

import br.com.coletivos.event.dto.EventResponseDto;
import br.com.coletivos.event.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/eventos")
@Tag(name = "Eventos", description = "Endpoints para gerenciamento do módulo de eventos")
public class EventController {

  private final EventService eventService;

  public EventController(EventService eventService) {
    this.eventService = eventService;
  }

  @GetMapping
  @Operation(summary = "Listar todos os eventos", description = "Retorna uma lista polimórfica com todos os eventos cadastrados.")
  @ApiResponse(responseCode = "200", description = "Lista recuperada com sucesso")
  public ResponseEntity<List<EventResponseDto>> listarTodos() {
    var eventos = eventService.listarTodos()
      .stream()
      .map(e -> new EventResponseDto(
              e.getId(),
              e.getNome(),
              e.getDescricao(),
              e.getLocalizacao(),
              e.getDataInicio(),
              e.getDataFim(),
              e.getHoraInicio(),
              e.getHoraFim(),
              e.getLinkExterno(),
              e.getQuantidadeInscricoes(),
              e.getVisibilidadePublico(),
              e.getStatusExecucao(),
              e.getClass().getSimpleName()
      ))
      .toList();

    return ResponseEntity.ok(eventos);
  }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar evento por ID", description = "Retorna os detalhes de um evento específico pelo seu identificador único.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Evento encontrado"),
        @ApiResponse(responseCode = "404", description = "Evento não encontrado")
    })
    public ResponseEntity<EventResponseDto> buscarPorId(
            @Parameter(description = "UUID do evento", required = true) @PathVariable UUID id) {
      var e = eventService.buscarPorId(id);
      var dto = new EventResponseDto(
              e.getId(),
              e.getNome(),
              e.getDescricao(),
              e.getLocalizacao(),
              e.getDataInicio(),
              e.getDataFim(),
              e.getHoraInicio(),
              e.getHoraFim(),
              e.getLinkExterno(),
              e.getQuantidadeInscricoes(),
              e.getVisibilidadePublico(),
              e.getStatusExecucao(),
              e.getClass().getSimpleName()
      );
      return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar evento", description = "Realiza a exclusão (ou inativação) do evento pelo ID informado.")
    @ApiResponses(value = {
      @ApiResponse(responseCode = "204", description = "Evento deletado com sucesso"),
      @ApiResponse(responseCode = "404", description = "Evento não encontrado")
    })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "UUID do evento a ser deletado", required = true) @PathVariable UUID id) {
      eventService.deletar(id);
      return ResponseEntity.noContent().build();
    }
}