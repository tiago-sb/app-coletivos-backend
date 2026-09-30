package br.com.coletivos.enrollment.repository;

import br.com.coletivos.enrollment.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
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
  
  // conflito de horário para membro, se existe algum conflito
  @Query("""
         SELECT COUNT(i) > 0
         FROM Inscricao i
         JOIN i.evento e
         WHERE i.membro.membroId = :membroId
           AND e.id <> :eventoId
           AND e.dataInicio <= :dataFim
           AND e.dataFim >= :dataInicio
           AND e.horaInicio < :horaFim
           AND e.horaFim > :horaInicio
         """)
  boolean existeConflitoHorarioMembro(
    @Param("membroId") UUID membroId,
    @Param("eventoId") UUID eventoId,
    @Param("dataInicio") LocalDate dataInicio,
    @Param("dataFim") LocalDate dataFim,
    @Param("horaInicio") LocalTime horaInicio,
    @Param("horaFim") LocalTime horaFim
  );

  // conflito de horário para usuário externo, se existe algum conflito
  @Query("""
         SELECT COUNT(i) > 0
         FROM Inscricao i
         JOIN i.evento e
         JOIN i.inscreve ins
         WHERE ins.cpf = :cpf
           AND e.id <> :eventoId
           AND e.dataInicio <= :dataFim
           AND e.dataFim >= :dataInicio
           AND e.horaInicio < :horaFim
           AND e.horaFim > :horaInicio
         """)
  boolean existeConflitoHorarioExterno(
    @Param("cpf") String cpf,
    @Param("eventoId") UUID eventoId,
    @Param("dataInicio") LocalDate dataInicio,
    @Param("dataFim") LocalDate dataFim,
    @Param("horaInicio") LocalTime horaInicio,
    @Param("horaFim") LocalTime horaFim
  );
}