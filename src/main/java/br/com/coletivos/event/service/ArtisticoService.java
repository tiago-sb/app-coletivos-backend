package br.com.coletivos.event.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.coletivos.event.dto.AtualizarArtisticoDto;
import br.com.coletivos.event.dto.CriarArtisticoDto;
import br.com.coletivos.event.model.Artista;
import br.com.coletivos.event.model.Artistico;
import br.com.coletivos.event.repository.ArtisticoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class ArtisticoService {
  private final ArtisticoRepository artisticoRepository;

  public ArtisticoService(ArtisticoRepository artisticoRepository) {
    this.artisticoRepository = artisticoRepository;
  }

  @Transactional
  public Artistico criar(CriarArtisticoDto dto) {
    var artistico = Artistico.builder()
      .nome(dto.nome())
      .descricao(dto.descricao())
      .localizacao(dto.localizacao())
      .dataInicio(dto.dataInicio())
      .dataFim(dto.dataFim())
      .horaInicio(dto.horaInicio())
      .horaFim(dto.horaFim())
      .linkExterno(dto.linkExterno())
      .quantidadeInscricoes(dto.quantidadeInscricoes())
      .visibilidadePublico(dto.visibilidadePublico())
      .statusExecucao(dto.statusExecucao())
      .build();

      if (dto.artistas() != null) {
        var listaArtistas = dto
          .artistas()
          .stream()
          .map(aDto -> 
            Artista.builder()
            .artistico(artistico)
            .nomeArtista(aDto.nomeArtista())
            .build()
          )
          .toList();
        
        artistico.setArtistas(listaArtistas);
      }

      return artisticoRepository.save(artistico);
  }

  @Transactional
  public Artistico atualizar(UUID id, AtualizarArtisticoDto dto) {
    var artistico = artisticoRepository.findById(id)
      .orElseThrow(() -> new EntityNotFoundException("Evento artístico não encontrado com ID: " + id));

    artistico.setNome(dto.nome());
    artistico.setDescricao(dto.descricao());
    artistico.setLocalizacao(dto.localizacao());
    artistico.setDataInicio(dto.dataInicio());
    artistico.setDataFim(dto.dataFim());
    artistico.setHoraInicio(dto.horaInicio());
    artistico.setHoraFim(dto.horaFim());
    artistico.setLinkExterno(dto.linkExterno());
    artistico.setQuantidadeInscricoes(dto.quantidadeInscricoes());
    artistico.setVisibilidadePublico(dto.visibilidadePublico());
    artistico.setStatusExecucao(dto.statusExecucao());

    artistico.getArtistas().clear();
    
    if (dto.artistas() != null) {
        var novosArtistas = dto
          .artistas()
          .stream()
          .map(aDto ->
            Artista.builder()
              .artistico(artistico)
              .nomeArtista(aDto.nomeArtista())
              .build()
          )
          .toList();
        
        artistico.getArtistas().addAll(novosArtistas);
    }

    return artisticoRepository.save(artistico);
  }
}
