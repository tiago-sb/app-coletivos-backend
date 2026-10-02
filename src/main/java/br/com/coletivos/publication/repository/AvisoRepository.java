package br.com.coletivos.publication.repository;

import br.com.coletivos.publication.model.Aviso;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AvisoRepository extends JpaRepository<Aviso, UUID> {

  @Query("""
         SELECT a FROM Aviso a
         WHERE a.coletivo.id = :coletivoId
           AND (a.dataExpiracao IS NULL OR a.dataExpiracao > :agora)
         ORDER BY a.fixado DESC, a.id DESC
         """)
  List<Aviso> findAtivosPorColetivo(
    @Param("coletivoId") UUID coletivoId,
    @Param("agora") LocalDateTime agora
  );

  @Query("""
         SELECT a FROM Aviso a
         WHERE a.coletivo.id = :coletivoId
           AND a.fixado = true
           AND (a.dataExpiracao IS NULL OR a.dataExpiracao > :agora)
         ORDER BY a.id DESC
         """)
  List<Aviso> findFixadosPorColetivo(
    @Param("coletivoId") UUID coletivoId,
    @Param("agora") LocalDateTime agora
  );

  // Busca avisos vinculados a um evento específico
  @Query("""
         SELECT a FROM Aviso a
         WHERE a.evento.id = :eventoId
           AND (a.dataExpiracao IS NULL OR a.dataExpiracao > :agora)
         ORDER BY a.fixado DESC, a.id DESC
         """)
  List<Aviso> findAtivosPorEvento(
    @Param("eventoId") UUID eventoId,
    @Param("agora") LocalDateTime agora
  );
}