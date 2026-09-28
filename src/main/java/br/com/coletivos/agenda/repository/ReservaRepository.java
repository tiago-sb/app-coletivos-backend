package br.com.coletivos.agenda.repository;

import br.com.coletivos.agenda.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, UUID> {
  List<Reserva> findByAgendaId(UUID agendaId);
  List<Reserva> findByAgendaColetivoId(UUID coletivoId);
}