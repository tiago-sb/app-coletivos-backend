package br.com.coletivos.complaint.repository;

import br.com.coletivos.complaint.model.DenunciaImagem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DenunciaImagemRepository extends JpaRepository<DenunciaImagem, UUID> {
  // Lista todas as imagens associadas a uma denúncia específica
  List<DenunciaImagem> findByDenunciaId(UUID denunciaId);

  // Deleta todas as imagens associadas a uma denúncia
  void deleteByDenunciaId(UUID denunciaId);

  // Busca uma imagem específica 
  Optional<DenunciaImagem> findByIdAndDenunciaId(UUID id, UUID denunciaId);
}