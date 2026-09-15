package br.com.coletivos.event.repository;

import br.com.coletivos.event.model.AcaoSocial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AcaoSocialRepository extends JpaRepository<AcaoSocial, UUID> {
}