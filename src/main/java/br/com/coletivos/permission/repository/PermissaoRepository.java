package br.com.coletivos.permission.repository;

import br.com.coletivos.permission.model.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository 
public interface PermissaoRepository extends JpaRepository<Permissao, UUID> {
  @Query("SELECT DISTINCT perm " +
    "FROM Vigencia v " +
    "JOIN v.papel pap " +
    "JOIN pap.permissoes perm " +
    "WHERE v.vinculo.id = :vinculoId " +
    "AND v.statusAtivoInativo = 'ATIVO'")
  List<Permissao> buscarPermissoesPorVinculoId(@Param("vinculoId") UUID vinculoId);
}