package br.com.coletivos.publication.repository;

import br.com.coletivos.publication.model.Ata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface AtaRepository extends JpaRepository<Ata, UUID> {
}
