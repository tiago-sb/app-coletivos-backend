package br.com.coletivos.palette.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.coletivos.palette.model.Palette;
import br.com.coletivos.common.model.VisibilidadePublico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository 
public interface PaletteRepository extends JpaRepository<Palette, UUID> {
  Page<Palette> findByVisibilidadePublico(VisibilidadePublico visibilidadePublico, Pageable pageable);
  Page<Palette> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}