package br.com.coletivos.agenda.repository;

import br.com.coletivos.agenda.model.Agenda;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AgendaRepository extends JpaRepository<Agenda, UUID> {
  Optional<Agenda> findByColetivoId(UUID coletivoId);
}