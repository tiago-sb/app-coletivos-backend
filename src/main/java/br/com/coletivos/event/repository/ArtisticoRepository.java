package br.com.coletivos.event.repository;

import br.com.coletivos.event.model.Artistico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ArtisticoRepository extends JpaRepository<Artistico, UUID> {
}