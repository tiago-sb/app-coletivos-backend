package br.com.coletivos.publication.repository;

import br.com.coletivos.publication.model.Artigo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ArtigoRepository extends JpaRepository<Artigo, UUID> {
}