package br.com.coletivos.enrollment.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.enrollment.dto.InscricaoExternoRequestDTO;
import br.com.coletivos.enrollment.dto.InscricaoMembroRequestDTO;
import br.com.coletivos.enrollment.dto.InscricaoResponseDTO;
import br.com.coletivos.enrollment.service.InscricaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/enrollment")
@Tag(name = "Inscrição", description = "Endpoints relativos às inscrições em eventos para membros e participantes externos")
public class InscricaoController {
  private final InscricaoService inscricaoService;

  public InscricaoController(InscricaoService inscricaoService) {
    this.inscricaoService = inscricaoService;
  }

  @PostMapping("/membros/{membroId}")
  @Operation(summary = "Inscrever membro interno", description = "Realiza a inscrição de um membro já cadastrado em um evento.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Inscrição efetuada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Membro já inscrito ou dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Membro ou Evento não encontrado")
  })
  public ResponseEntity<InscricaoResponseDTO> inscreverMembro(
      @PathVariable UUID membroId,
      @RequestBody @Valid InscricaoMembroRequestDTO dto) {
    var response = inscricaoService.inscreverMembro(membroId, dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @PostMapping("/externos")
  @Operation(summary = "Inscrever usuário externo", description = "Realiza a inscrição pública de uma pessoa externa em um evento.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Inscrição efetuada com sucesso"),
    @ApiResponse(responseCode = "400", description = "CPF já inscrito no evento ou dados inválidos"),
    @ApiResponse(responseCode = "404", description = "Evento não encontrado")
  })
  public ResponseEntity<InscricaoResponseDTO> inscreverExterno(
      @RequestBody @Valid InscricaoExternoRequestDTO dto) {
    var response = inscricaoService.inscreverExterno(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/eventos/{eventoId}")
  @Operation(summary = "Listar inscrições por evento", description = "Retorna a lista de todas as pessoas (membros e externos) inscritas em um evento.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Lista de inscrições retornada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Evento não encontrado")
  })
  public ResponseEntity<List<InscricaoResponseDTO>> listarPorEvento(
      @PathVariable UUID eventoId) {
    var response = inscricaoService.listarPorEvento(eventoId);
    
    return ResponseEntity.ok(response);
  }
}