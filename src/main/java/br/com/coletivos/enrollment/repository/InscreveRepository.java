package br.com.coletivos.enrollment.repository;

import br.com.coletivos.enrollment.model.Inscreve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface InscreveRepository extends JpaRepository<Inscreve, UUID> {
  Optional<Inscreve> findByCpf(String cpf);
  boolean existsByCpf(String cpf);
}