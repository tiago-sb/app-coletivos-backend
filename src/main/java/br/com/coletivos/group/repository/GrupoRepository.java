package br.com.coletivos.group.repository;

import br.com.coletivos.group.model.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, UUID> {
  List<Grupo> findByColetivoId(UUID coletivoId);

  @Query ("SELECT v.grupo FROM Vinculo v WHERE v.membro.membroId = :membroId AND v.statusAtivoInativo = 'ATIVO'")
  List<Grupo> buscarGruposPorMembroId(@Param ("membroId") UUID membroId);
}
