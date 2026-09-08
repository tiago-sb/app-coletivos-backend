package br.com.coletivos.collective.repository;

import br.com.coletivos.collective.model.Coletivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ColetivoRepository extends JpaRepository<Coletivo, UUID> {
}