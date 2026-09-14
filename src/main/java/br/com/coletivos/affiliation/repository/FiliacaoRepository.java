package br.com.coletivos.affiliation.repository;

import br.com.coletivos.affiliation.model.Filiacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface FiliacaoRepository extends JpaRepository<Filiacao, UUID> {
  List<Filiacao> findByColetivoId(UUID coletivoId);
  
  @Query("SELECT f FROM Filiacao f JOIN FETCH f.coletivo WHERE f.membro.membroId = :membroId")
  List<Filiacao> findByMembroId(@Param("membroId") UUID membroId);
}