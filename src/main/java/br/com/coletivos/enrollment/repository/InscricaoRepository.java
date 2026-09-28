package br.com.coletivos.enrollment.repository;

import br.com.coletivos.enrollment.model.Inscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, UUID> {
  boolean existsByEventoIdAndMembroMembroId(UUID eventoId, UUID membroId);

  boolean existsByEventoIdAndInscreveCpf(UUID eventoId, String cpf);

  List<Inscricao> findByEventoId(UUID eventoId);

  List<Inscricao> findByMembroMembroId(UUID membroId);
}