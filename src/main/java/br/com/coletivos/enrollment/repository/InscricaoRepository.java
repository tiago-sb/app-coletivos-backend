package br.com.coletivos.enrollment.repository;

import br.com.coletivos.enrollment.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, UUID> {
  boolean existsByEventoIdAndMembroMembroId(UUID eventoId, UUID membroId);

  boolean existsByEventoIdAndInscreveCpf(UUID eventoId, String cpf);

  List<Inscricao> findByEventoId(UUID eventoId);

  List<Inscricao> findByMembroMembroId(UUID membroId);

  // Conta o total de inscrições para um determinado evento
  long countByEventoId(UUID eventoId);

  // Opcional: Verifica se o evento já atingiu o limite de inscrições
  @Query("""
          SELECT (COUNT(i) >= e.quantidadeInscricoes)
          FROM Event e
          LEFT JOIN Inscricao i ON i.evento.id = e.id
          WHERE e.id = :eventoId
          GROUP BY e.id, e.quantidadeInscricoes
          """)
  boolean atingiuLimiteInscricoes(@Param("eventoId") UUID eventoId);
}