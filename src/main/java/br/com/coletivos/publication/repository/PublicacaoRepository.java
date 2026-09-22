package br.com.coletivos.publication.repository;

import br.com.coletivos.publication.model.Publicacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PublicacaoRepository extends JpaRepository<Publicacao, UUID> {
  // Lista publicações vinculadas a um coletivo (grupo/coletivo)
  List<Publicacao> findByColetivoId(UUID coletivoId);

  // Lista publicações de um membro específico através da tabela associativa membro_publicacao
  @Query("SELECT p FROM Publicacao p JOIN p.autores a WHERE a.membro.id = :membroId")
  List<Publicacao> findByMembroId(@Param("membroId") UUID membroId);
}