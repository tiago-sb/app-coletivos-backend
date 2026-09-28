package br.com.coletivos.complaint.controller;

import br.com.coletivos.complaint.dto.DenunciaImagemRequestDto;
import br.com.coletivos.complaint.dto.DenunciaImagemResponseDto;
import br.com.coletivos.complaint.dto.DenunciaRequestDto;
import br.com.coletivos.complaint.dto.DenunciaResponseDto;
import br.com.coletivos.complaint.service.DenunciaImagemService;
import br.com.coletivos.complaint.service.DenunciaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/complaint")
@Tag(name = "Denúncia", description = "Endpoints para registro de denúncias.")
public class DenunciaController {

  private final DenunciaService denunciaService;
  private final DenunciaImagemService denunciaImagemService;

  public DenunciaController(
      DenunciaService denunciaService,
      DenunciaImagemService denunciaImagemService) {
    
    this.denunciaService = denunciaService;
    this.denunciaImagemService = denunciaImagemService;
  }

  @PostMapping
  @Operation(summary = "Criar denúncia", description = "Registra uma nova denúncia no sistema.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Denúncia registrada com sucesso"),
    @ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
  })
  public ResponseEntity<DenunciaResponseDto> criar(@RequestBody @Valid DenunciaRequestDto dto) {
    var response = denunciaService.criar(dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Buscar denúncia por ID", description = "Retorna os detalhes de uma denúncia ativa específica.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Denúncia encontrada"),
    @ApiResponse(responseCode = "404", description = "Denúncia não encontrada ou inativa")
  })
  public ResponseEntity<DenunciaResponseDto> buscarPorId(@PathVariable UUID id) {
    return ResponseEntity.ok(denunciaService.buscarPorId(id));
  }

  @GetMapping
  @Operation(summary = "Listar todas as denúncias ativas", description = "Retorna a lista de todas as denúncias ativas.")
  @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
  public ResponseEntity<List<DenunciaResponseDto>> listarTodasAtivas() {
    return ResponseEntity.ok(denunciaService.listarTodasAtivas());
  }

  @PatchMapping("/{id}/desativar")
  @Operation(summary = "Desativar denúncia", description = "Altera o status da denúncia.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Denúncia desativada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Denúncia não encontrada")
  })
  public ResponseEntity<Void> desativar(@PathVariable UUID id) {
    denunciaService.desativar(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{denunciaId}/images")
  @Operation(summary = "Adicionar imagem a uma denúncia", description = "Anexa uma nova URL de imagem a uma denúncia ativa.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Imagem adicionada com sucesso"),
    @ApiResponse(responseCode = "400", description = "URL inválida fornecida"),
    @ApiResponse(responseCode = "404", description = "Denúncia não encontrada")
  })
  public ResponseEntity<DenunciaImagemResponseDto> adicionarImagem(
      @PathVariable UUID denunciaId,
      @RequestBody @Valid DenunciaImagemRequestDto dto) {
    var response = denunciaImagemService.adicionarImagem(denunciaId, dto);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

  @GetMapping("/{denunciaId}/images")
  @Operation(summary = "Listar imagens da denúncia", description = "Retorna a lista de todas as imagens associadas a uma denúncia.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Lista de imagens retornada com sucesso"),
    @ApiResponse(responseCode = "404", description = "Denúncia não encontrada")
  })
  public ResponseEntity<List<DenunciaImagemResponseDto>> listarImagens(@PathVariable UUID denunciaId) {
    return ResponseEntity.ok(denunciaImagemService.listarPorDenuncia(denunciaId));
  }

  @DeleteMapping("/{denunciaId}/images/{imagemId}")
  @Operation(summary = "Deletar imagem de uma denúncia", description = "Remove individualmente uma imagem vinculada a uma denúncia pelo ID da imagem.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Imagem removida com sucesso"),
    @ApiResponse(responseCode = "404", description = "Denúncia ou imagem não encontrada")
  })
  public ResponseEntity<Void> deletarImagem(
      @PathVariable UUID denunciaId,
      @PathVariable UUID imagemId) {
    denunciaImagemService.deletarImagem(denunciaId, imagemId);
    
    return ResponseEntity.noContent().build();
  }
}