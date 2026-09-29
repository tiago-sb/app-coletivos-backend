package br.com.coletivos.publication.service;

import br.com.coletivos.publication.repository.ComentarioRepository;
import br.com.coletivos.publication.repository.PublicacaoRepository;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.member.repository.MembroRepository;

import br.com.coletivos.publication.dto.ComentarioCreateRequestDto;
import br.com.coletivos.publication.dto.ComentarioResponseDto;
import br.com.coletivos.publication.dto.ComentarioUpdateRequestDto;

import br.com.coletivos.publication.model.Comentario;

import br.com.coletivos.common.model.StatusAtivoInativo;

@Service 
public class ComentarioService {
  private final ComentarioRepository comentarioRepository;
  private final PublicacaoRepository publicacaoRepository;
  private final MembroRepository membroRepository;

  public ComentarioService(
      ComentarioRepository comentarioRepository,
      PublicacaoRepository publicacaoRepository,
      MembroRepository membroRepository) {

    this.comentarioRepository = comentarioRepository;
    this.publicacaoRepository = publicacaoRepository;
    this.membroRepository = membroRepository;
  }

  @Transactional
  public ComentarioResponseDto criar(ComentarioCreateRequestDto dto) {
    var publicacao = publicacaoRepository.findById(dto.publicacaoId())
      .orElseThrow(() -> new IllegalArgumentException("Publicação não encontrada com ID: " + dto.publicacaoId()));

    var comentario = new Comentario();
    comentario.setPublicacao(publicacao);
    comentario.setTexto(dto.texto());
    comentario.setDataComentario(LocalDateTime.now());
    comentario.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    if (dto.membroId() != null) {
      var membro = membroRepository.findById(dto.membroId())
        .orElseThrow(() -> new IllegalArgumentException("Membro não encontrado com ID: " + dto.membroId()));

      comentario.setMembro(membro);
    } else {
      if (dto.nomeAutorAnonimo() == null || dto.nomeAutorAnonimo().isBlank()) {
        throw new IllegalArgumentException("É necessário informar o membro ou o nome do autor anônimo.");
      }

      comentario.setNomeAutorAnonimo(dto.nomeAutorAnonimo());
      comentario.setEmailAutorAnonimo(dto.emailAutorAnonimo());
    }

    var salvo = comentarioRepository.save(comentario);

    return fromEntity(salvo);
  }

  @Transactional
  public ComentarioResponseDto alterar(UUID comentarioId, ComentarioUpdateRequestDto dto) {
    var comentario = comentarioRepository.findById(comentarioId)
      .orElseThrow(() -> new IllegalArgumentException("Comentário não encontrado com ID: " + comentarioId));

    if (comentario.getStatusAtivoInativo() == StatusAtivoInativo.INATIVO) {
      throw new IllegalStateException("Não é possível alterar um comentário inativo.");
    }

    comentario.setTexto(dto.texto());
    var atualizado = comentarioRepository.save(comentario);
    
    return fromEntity(atualizado);
  }

  @Transactional
  public List<ComentarioResponseDto> listarPorPublicacao(UUID publicacaoId) {
    return comentarioRepository.buscarComentariosComAutor(publicacaoId, StatusAtivoInativo.ATIVO)
      .stream()
      .map(comentario -> fromEntity(comentario))
      .toList();
  }

  @Transactional
  public void inativar(UUID comentarioId) {
    var comentario = comentarioRepository.findById(comentarioId)
      .orElseThrow(() -> new IllegalArgumentException("Comentário não encontrado com ID: " + comentarioId));

    comentario.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    
    comentarioRepository.save(comentario);
  }
  
  @Transactional
  public void ativar(UUID comentarioId) {
    var comentario = comentarioRepository.findById(comentarioId)
      .orElseThrow(() -> new IllegalArgumentException("Comentário não encontrado com ID: " + comentarioId));

    comentario.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);
    
    comentarioRepository.save(comentario);
  }

  public static ComentarioResponseDto fromEntity(Comentario comentario) {
    boolean possuiMembro = comentario.getMembro() != null;

    // se o comentário foi feito por um membro 
    // pegamos o nome dele, senao pegamos o nome do autor anônimo
    String nome = possuiMembro ? comentario.getMembro().getNome() 
      : comentario.getNomeAutorAnonimo();

    // se o comentário foi feito por um membro
    // pegamos o email dele, senão pegamos o email do autor anônimo
    String email = possuiMembro ? comentario.getMembro().getEmail() 
      : comentario.getEmailAutorAnonimo();
    
    // se o comentário foi feito por um membro
    // pegamos seu ID, senão pegamos null 
    UUID membroId = possuiMembro ? comentario.getMembro().getMembroId() : null;

    return new ComentarioResponseDto(
        comentario.getId(),
        comentario.getPublicacao().getId(),
        membroId,
        nome,
        email,
        comentario.getTexto(),
        comentario.getDataComentario(),
        comentario.getStatusAtivoInativo());
  }
}
