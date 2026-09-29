package br.com.coletivos.affiliation.repository;

import br.com.coletivos.affiliation.model.Filiacao;
import br.com.coletivos.common.model.StatusAtivoInativo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface FiliacaoRepository extends JpaRepository<Filiacao, UUID> {
  List<Filiacao> findByColetivoId(UUID coletivoId);
  
  @Query("SELECT f FROM Filiacao f JOIN FETCH f.coletivo WHERE f.membro.membroId = :membroId")
  List<Filiacao> findByMembroId(@Param("membroId") UUID membroId);

  // Filições ativas gerais com data_entrada entre um intervalo
  List<Filiacao> findByStatusAtivoInativoAndDataEntradaBetweenOrderByDataEntradaDesc(
    StatusAtivoInativo status,
    LocalDate inicio,
    LocalDate fim
  );

  // Filições ativas com data_entrada entre um intervalo
  // Filiações de um coletivo específico
  List<Filiacao> findByColetivoIdAndStatusAtivoInativoAndDataEntradaBetweenOrderByDataEntradaDesc(
    UUID coletivoId,
    StatusAtivoInativo status,
    LocalDate inicio,
    LocalDate fim
  );

  // Consulta para membros ativos no intervalo
  // a regra de negócio é: dataEntrada <= fim (começaram antes do fim)
  // && (dataSaida >= inicio OU dataSaida IS NULL)) 
  // (terminaram depois do inicio do intervalo, ou ainda não terminaram)
  @Query("""
         SELECT f FROM Filiacao f
         JOIN FETCH f.membro
         JOIN FETCH f.coletivo
         WHERE f.statusAtivoInativo = :status
           AND f.dataEntrada <= :fim
           AND (f.dataSaida IS NULL OR f.dataSaida >= :inicio)
         ORDER BY f.dataEntrada DESC
         """)
  List<Filiacao> buscarFiliacoesVigentesNoIntervalo(
      @Param("status") StatusAtivoInativo status,
      @Param("inicio") LocalDate inicio,
      @Param("fim") LocalDate fim
  );
}