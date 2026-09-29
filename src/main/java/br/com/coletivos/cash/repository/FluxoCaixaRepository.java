package br.com.coletivos.cash.repository;

import br.com.coletivos.cash.model.FluxoCaixa;
import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.common.model.StatusAtivoInativo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FluxoCaixaRepository extends JpaRepository<FluxoCaixa, UUID> {
  // extrato geral do coletivo (entradas + saídas) ordenado 
  List<FluxoCaixa> findByColetivoIdAndStatusAtivoInativoOrderByDataMovimentacaoDesc(
          UUID coletivoId, StatusAtivoInativo status);

  // extrato geral filtrado por tipo (entrada/saída) ordenado
  List<FluxoCaixa> findByColetivoIdAndTipoAndStatusAtivoInativoOrderByDataMovimentacaoDesc(
          UUID coletivoId, TipoMovimentacao tipo, StatusAtivoInativo status);

  // saldo total de um coletivo
  // se o f.tipo == entrada -> saldo
  // se o f.tipo == saido -> -saldo
  // valor final = saldo +/- saldo ....
  // não queremos valores null, por isso o COALESCE
  @Query("""
          SELECT COALESCE(SUM(CASE WHEN f.tipo = 'ENTRADA' THEN f.valor ELSE -f.valor END), 0)
          FROM FluxoCaixa f
          WHERE f.coletivo.id = :coletivoId
            AND f.statusAtivoInativo = :status
          """)
  BigDecimal calcularSaldoPorColetivo( 
          @Param("coletivoId") UUID coletivoId, 
          @Param("status") StatusAtivoInativo status);

  // busca uma movimentação específica
  Optional<FluxoCaixa> findByIdAndStatusAtivoInativo(UUID id, StatusAtivoInativo status);
}