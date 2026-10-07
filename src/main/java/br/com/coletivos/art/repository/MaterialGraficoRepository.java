package br.com.coletivos.art.repository;

import br.com.coletivos.art.model.MaterialGrafico;
import br.com.coletivos.common.model.TipoMaterialGrafico;
import br.com.coletivos.common.model.StatusAtivoInativo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MaterialGraficoRepository extends JpaRepository<MaterialGrafico, UUID> {

  // Busca por ID garantindo que pertence ao coletivo específico
  Optional<MaterialGrafico> findByIdAndColetivoId(UUID id, UUID coletivoId);

  // Listar materiais ativos de um coletivo
  List<MaterialGrafico> findByColetivoIdAndStatusAtivoInativoOrderByDataCriacaoDesc(
    UUID coletivoId,
    StatusAtivoInativo status
  );

  // Listar materiais por tipo (POST_INSTAGRAM, BANNER, etc) em um coletivo
  List<MaterialGrafico> findByColetivoIdAndTipoMaterialAndStatusAtivoInativoOrderByDataCriacaoDesc(
    UUID coletivoId,
    TipoMaterialGrafico tipoMaterial,
    StatusAtivoInativo status
  );

  // Listar materiais vinculados a um evento específico
  List<MaterialGrafico> findByEventoIdAndStatusAtivoInativo(UUID eventoId, StatusAtivoInativo status);

  // Listar materiais vinculados a uma publicação específica
  List<MaterialGrafico> findByPublicacaoIdAndStatusAtivoInativo(UUID publicacaoId, StatusAtivoInativo status);

  // Listar produções gráficas de um designer/membro do coletivo
  List<MaterialGrafico> findByDesignerResponsavelMembroIdAndStatusAtivoInativoOrderByDataCriacaoDesc(
    UUID designerId,
    StatusAtivoInativo status
  );

  // Busca paginada por termo no título ou descrição
  @Query("""
      SELECT m FROM MaterialGrafico m
      WHERE m.coletivo.id = :coletivoId
        AND m.statusAtivoInativo = :status
        AND (LOWER(m.titulo) LIKE LOWER(CONCAT('%', :termo, '%')) 
             OR LOWER(m.descricao) LIKE LOWER(CONCAT('%', :termo, '%')))
      ORDER BY m.dataCriacao DESC
      """)
  Page<MaterialGrafico> buscarPorTermoEColetivo(
    @Param("coletivoId") UUID coletivoId,
    @Param("termo") String termo,
    @Param("status") StatusAtivoInativo status,
    Pageable pageable
  );
}