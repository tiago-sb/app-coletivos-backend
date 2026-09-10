package br.com.coletivos.bond.repository;

import br.com.coletivos.bond.model.Vinculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface VinculoRepository extends JpaRepository<Vinculo, UUID> {
  List<Vinculo> findByGrupoId(UUID grupoId);
  
  @Query("SELECT v FROM Vinculo v WHERE v.membro.membroId = :membroId")
  List<Vinculo> findByMembroIdCustom(@Param("membroId") UUID membroId);
}
