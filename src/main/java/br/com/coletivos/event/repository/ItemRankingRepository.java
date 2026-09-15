package br.com.coletivos.event.repository;

import br.com.coletivos.event.model.ItemRanking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ItemRankingRepository extends JpaRepository<ItemRanking, UUID> {
}