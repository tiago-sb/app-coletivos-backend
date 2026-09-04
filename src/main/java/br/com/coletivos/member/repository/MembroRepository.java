package br.com.coletivos.member.repository;

import br.com.coletivos.member.model.Membro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MembroRepository extends JpaRepository<Membro, UUID> {
  Optional<Membro> findByEmail(String email);

  Optional<Membro> findByCpf(String cpf);

  Optional<Membro> findByMatricula(String matricula);
}