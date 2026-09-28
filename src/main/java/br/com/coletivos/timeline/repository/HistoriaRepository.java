package br.com.coletivos.timeline.repository;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.timeline.model.Historia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface HistoriaRepository extends JpaRepository<Historia, UUID> {
  // Lista todas as histórias ativas de uma linha temporal
  // ordenadas pela data mais recentes primeiro
  List<Historia> findByLinhaTemporalIdAndStatusAtivoInativoOrderByDataHistoriaDesc(UUID linhaTemporalId,
      StatusAtivoInativo status);

  // Lista todas as histórias ativas
  // selecionadas pelo ID do Coletivo
  List<Historia> findByLinhaTemporalColetivoIdAndStatusAtivoInativoOrderByDataHistoriaDesc(UUID coletivoId,
      StatusAtivoInativo status);

  // Busca uma história ativa por ID
  Optional<Historia> findByIdAndStatusAtivoInativo(UUID id, StatusAtivoInativo status);
}