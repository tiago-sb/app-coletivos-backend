package br.com.coletivos.event.repository;

import br.com.coletivos.event.model.Academico;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AcademicoRepository extends JpaRepository<Academico, UUID> {}