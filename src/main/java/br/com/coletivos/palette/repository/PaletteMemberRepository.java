package br.com.coletivos.palette.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.coletivos.palette.model.PaletteMember;
import br.com.coletivos.palette.model.PaletteMemberId;

@Repository 
public interface PaletteMemberRepository extends JpaRepository<PaletteMember, PaletteMemberId> {
  List<PaletteMember> findByPaletaId(UUID paletaId);
  Page<PaletteMember> findByMembroMembroId(UUID membroId, Pageable pageable);
  boolean existsByIdMembroIdAndIdPaletaId(UUID membroId, UUID paletaId);
  void deleteByIdMembroIdAndIdPaletaId(UUID membroId, UUID paletaId);
  void deleteByPaletaId(UUID paletaId);
}