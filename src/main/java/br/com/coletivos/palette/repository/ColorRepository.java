package br.com.coletivos.palette.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.coletivos.palette.model.Color;

@Repository 
public interface ColorRepository extends JpaRepository<Color, UUID> {
  List<Color> findByPaletaId(UUID paletaId);
  void deleteByPaletaId(UUID paletaId);
}