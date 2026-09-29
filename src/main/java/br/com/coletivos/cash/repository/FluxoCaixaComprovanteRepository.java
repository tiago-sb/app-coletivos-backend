package br.com.coletivos.cash.repository;

import br.com.coletivos.cash.model.FluxoCaixaComprovante;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FluxoCaixaComprovanteRepository extends JpaRepository<FluxoCaixaComprovante, UUID> {
  // Lista dos comprovantes associados a um lançamento do fluxo de caixa
  List<FluxoCaixaComprovante> findByFluxoCaixaId(UUID fluxoCaixaId);

  // Busca um comprovante específico
  Optional<FluxoCaixaComprovante> findByIdAndFluxoCaixaId(UUID id, UUID fluxoCaixaId);

  // Remove todos os comprovantes atrelados a um lançamento
  void deleteByFluxoCaixaId(UUID fluxoCaixaId);
}