package br.com.coletivos.event.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.coletivos.event.dto.AtualizarAcaoSocialDto;
import br.com.coletivos.event.dto.CriarAcaoSocialDto;
import br.com.coletivos.event.model.AcaoSocial;
import br.com.coletivos.event.service.AcaoSocialService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController 
@RequestMapping("/api/eventos/acoes-sociais")
@Tag(name = "Eventos (Ações Sociais)", description = "Endpoints para gerenciamento de eventos de ação social")
public class AcaoSocialController {
  private final AcaoSocialService acaoSocialService;

  public AcaoSocialController(AcaoSocialService acaoSocialService) {
    this.acaoSocialService = acaoSocialService;
  }

    @PostMapping
    @Operation(summary = "Criar ação social", description = "Cadastra um novo evento do tipo ação social informando seu público-alvo.")
    public ResponseEntity<AcaoSocial> criar(@RequestBody @Valid CriarAcaoSocialDto dto) {
      var novaAcaoSocial = acaoSocialService.criar(dto);
      return ResponseEntity.status(HttpStatus.CREATED).body(novaAcaoSocial);
    }

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar ação social", description = "Altera os dados de uma ação social existente.")
  public ResponseEntity<AcaoSocial> atualizar(
          @PathVariable UUID id, 
          @RequestBody @Valid AtualizarAcaoSocialDto dto) {
    var acaoSocialAtualizada = acaoSocialService.atualizar(id, dto);
    return ResponseEntity.ok(acaoSocialAtualizada);
  }
}
