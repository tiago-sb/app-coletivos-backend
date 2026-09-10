package br.com.coletivos.term.repository;

import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.term.model.Vigencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface VigenciaRepository extends JpaRepository<Vigencia, UUID> {
  List<Vigencia> findByVinculoId(UUID vinculoId);
  List<Vigencia> findByPapelId(UUID papelId);
  
  @Query("SELECT v.papel FROM Vigencia v WHERE v.vinculo.membro.membroId = :membroId AND v.statusAtivoInativo = 'ATIVO'")
  List<Paper> buscarPapeisPorMembroId(@Param("membroId") UUID membroId);

  @Query("SELECT DISTINCT perm " +
       "FROM Vigencia v " +
       "JOIN v.papel pap " +
       "JOIN pap.permissoes perm " +
       "WHERE v.vinculo.membro.membroId = :membroId " +
       "AND v.statusAtivoInativo = 'ATIVO'")
  List<Permissao> buscarPermissoesPorMembroId(@Param("membroId") UUID membroId);
}
