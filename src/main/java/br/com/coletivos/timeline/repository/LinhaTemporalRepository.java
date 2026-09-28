package br.com.coletivos.timeline.repository;

import br.com.coletivos.timeline.model.LinhaTemporal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface LinhaTemporalRepository extends JpaRepository<LinhaTemporal, UUID> {
  // Busca a linha temporal vinculada a um coletivo específico
  Optional<LinhaTemporal> findByColetivoId(UUID coletivoId);

  // Verifica se um coletivo já possui uma linha temporal
  boolean existsByColetivoId(UUID coletivoId);
}