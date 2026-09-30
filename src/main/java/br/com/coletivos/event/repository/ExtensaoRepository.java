package br.com.coletivos.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

import br.com.coletivos.event.model.EventoExtensao;

@Repository 
public interface ExtensaoRepository extends JpaRepository<EventoExtensao, UUID> {
}