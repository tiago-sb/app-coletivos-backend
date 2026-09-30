package br.com.coletivos.event.repository;

import br.com.coletivos.event.model.EventoComposto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EventoCompostoRepository extends JpaRepository<EventoComposto, UUID> {

  // EventoComposto trazendo junto a lista de subeventos
  // [Evento Composto]
  // -> [Lista de Subeventos (nome, descricao, ...)]
  @Query("""
         SELECT ec FROM EventoComposto ec
         LEFT JOIN FETCH ec.subeventos es
         LEFT JOIN FETCH es.subevento
         WHERE ec.id = :id
         """)
  Optional<EventoComposto> findByIdWithSubeventos(@Param("id") UUID id);

  // Verifica se um determinado subevento pertence a um evento composto
  @Query("""
         SELECT COUNT(es) > 0
         FROM EventoSubevento es
         WHERE es.eventoComposto.id = :eventoCompostoId
           AND es.subevento.id = :subeventoId
         """)
  boolean isSubeventoDoComposto(
    @Param("eventoCompostoId") UUID eventoCompostoId,
    @Param("subeventoId") UUID subeventoId
  );
}