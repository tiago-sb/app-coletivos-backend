package br.com.coletivos.event.dto;

import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

public record EventoCompostoRequestDTO(
  @NotBlank(message = "O nome do evento composto é obrigatório")
  @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
  String nome,

  String descricao,

  String localizacao,

  @NotNull(message = "A data de início é obrigatória")
  LocalDate dataInicio,

  @NotNull(message = "A data de fim é obrigatória")
  LocalDate dataFim,

  LocalTime horaInicio,

  LocalTime horaFim,

  String linkExterno,

  Integer quantidadeInscricoes, // Limite global de vagas do evento guarda-chuva (opcional)

  @NotNull(message = "A visibilidade do público é obrigatória")
  VisibilidadePublico visibilidadePublico,

  @NotNull(message = "O status de execução é obrigatório")
  StatusExecucao statusExecucao,

  UUID grupoOrigemId,

  UUID papelOrigemId,

  UUID grupoAlvoId,

  UUID papelAlvoId,

  Boolean permiteInscricaoAvulsa, // Se true, o usuário pode se inscrever direto no subevento sem se inscrever na raíz

  List<SubeventoItemDTO> subeventos
) {}